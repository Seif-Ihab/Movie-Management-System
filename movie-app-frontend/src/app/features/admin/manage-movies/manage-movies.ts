import { Component, OnInit, inject } from '@angular/core';
import { MovieService } from '../../../core/services/movie.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-manage-movies',
  standalone: true, 
  imports: [CommonModule],
  templateUrl: './manage-movies.html',
  styleUrl: './manage-movies.css'
})
export class ManageMovies implements OnInit {
  private movieService = inject(MovieService);
  movies: any[] = [];
  selectedMovieIds = new Set<string>(); 

  ngOnInit() {
    this.loadMovies();
  }

  loadMovies() {
    this.movieService.getAllMovies(0, 100).subscribe({
      next: (data) => this.movies = data.content, 
      error: (err) => console.error('Error loading movies', err)
    });
  }

  toggleSelection(imdbId: string) {
    if (this.selectedMovieIds.has(imdbId)) {
      this.selectedMovieIds.delete(imdbId);
    } else {
      this.selectedMovieIds.add(imdbId);
    }
  }

 onDeleteSingle(imdbId: string) {
  if (confirm('Are you sure you want to delete this movie?')) {
    this.movieService.adminDeleteMovies([imdbId]).subscribe({
      next: () => {
        this.movies = this.movies.filter(movie => movie.imdbId !== imdbId);
        
        if (this.selectedMovieIds.has(imdbId)) {
          this.selectedMovieIds.delete(imdbId);
        }
      },
      error: (err) => {
        alert('Failed to delete movie. Please try again.');
        console.error(err);
      }
    });
  }
}

  deleteSelectedMovies() {
  if (this.selectedMovieIds.size === 0) return;

  if (confirm(`Are you sure you want to delete ${this.selectedMovieIds.size} movies?`)) {
    const idsArray = Array.from(this.selectedMovieIds);
    
    this.movieService.adminDeleteMovies(idsArray).subscribe({
      next: () => {
        this.movies = this.movies.filter(movie => !this.selectedMovieIds.has(movie.imdbId));
        
        this.selectedMovieIds.clear();
        
      },
      error: (err) => console.error('Bulk delete failed', err)
    });
  }
}
}