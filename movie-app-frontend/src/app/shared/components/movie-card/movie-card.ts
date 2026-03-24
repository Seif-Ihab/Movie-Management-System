import { Component, model, output, inject } from '@angular/core';
import { Router } from '@angular/router';
import { Movie } from '../../../core/models/movie.model';
import { MovieService } from '../../../core/services/movie.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-movie-card',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './movie-card.html',
  styleUrl: './movie-card.css'
})
export class MovieCard {

  movie = model.required<Movie>(); 
  toggleFavorite = output<Movie>();

  private router = inject(Router);
  private movieService = inject(MovieService); 

  goToDetails() {
    const id = this.movie().imdbId;
    this.router.navigate(['/movie', id]); 
  }

  onToggleFav(event: Event) {

    if (event) event.stopPropagation();

    const movieData = this.movie();
    const isCurrentlyFav = movieData.favorite;
    const imdbId = movieData.imdbId;

  
  this.movie.set({ ...movieData, favorite: !isCurrentlyFav });

  if (isCurrentlyFav) {
    this.movieService.removeFavorite(imdbId).subscribe({
      next: () => {
        console.log('Removed from Database');
        this.toggleFavorite.emit(this.movie());
      },
      error: (err) => {
        this.movie.set(movieData);
        console.error('Delete failed:', err);
      }
    });
  } else {
    this.movieService.addFavorite(imdbId).subscribe({
      next: () => {
        console.log('Added to Database');
        this.toggleFavorite.emit(this.movie());
      },
      error: (err) => {
        this.movie.set(movieData);
        console.error('Add failed:', err);
      }
    });
  }
  }
}