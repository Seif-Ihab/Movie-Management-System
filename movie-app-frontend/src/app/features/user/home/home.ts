import { Component, signal, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MovieCard } from '../../../shared/components/movie-card/movie-card';
import { MovieService } from '../../../core/services/movie.service';
import { Movie } from '../../../core/models/movie.model';
import { PaginationButton } from '../../../shared/components/pagination-button/pagination-button';
import { Router } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, MovieCard, PaginationButton],
  templateUrl: './home.html',
  styleUrl: './home.css'
})
export class Home implements OnInit {

  private movieService = inject(MovieService);
  private router = inject(Router);

  movies = signal<Movie[]>([]);
  userName = signal<string>('Guest');
  currentPage = signal<number>(0);
  totalPages = signal<number>(0);
  showingFavorites = signal<boolean>(false);

  ngOnInit() {
    this.getUserData();
    this.loadMovies(0);
  }

  getUserData() {
    const savedName = localStorage.getItem('displayName');
    if (savedName) {
      this.userName.set(savedName);
    }
  }

  loadMovies(page: number = 0) {
    const fetchObservable = this.showingFavorites() 
      ? this.movieService.getFavorites(page, 9) 
      : this.movieService.getAllMovies(page, 9);

    fetchObservable.subscribe({
      next: (res: any) => {

        const data = res.content || res;

        this.movies.set(data);
        this.totalPages.set(res.totalPages || 0);
        this.currentPage.set(page);
      },
      error: (err: any) => console.error('Error loading data:', err)
    });
  }

  toggleFavoritesFilter() {
    this.showingFavorites.update(prev => !prev);
    this.loadMovies(0); 
  }

onSearch(value: string, type: string) {
  if (!value) {
    this.showingFavorites.set(false);
    this.loadMovies(0);
    return;
  }

  this.currentPage.set(0);

  if (type === 'id') {
    this.movieService.getMovieFromDb(value).subscribe({ 
      next: (res) => {
        this.movies.set(res ? [res] : []);
        this.totalPages.set(1); 
      },
      error: () => this.movies.set([])
    });
  } else {
    
    const title = type === 'title' ? value : undefined;
    const year = type === 'year' ? value : undefined;

    this.movieService.searchMovies(title, year, 0, 9).subscribe({
      next: (res: any) => {
        
        this.movies.set(res.content || []);
        this.totalPages.set(res.totalPages || 0);
      },
      error: () => {
        this.movies.set([]);
        this.totalPages.set(0);
      }
    });
  }
}

  handleToggleFavorite(movie: Movie) {
    if (this.showingFavorites()) {
     this.movies.update(prev => prev.filter(m => m.imdbId !== movie.imdbId));
   }
  }

  goToDetails(imdbId: string) {
  if (imdbId) {
    this.router.navigate(['/movie', imdbId]); 
  }}
}