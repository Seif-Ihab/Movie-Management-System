import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { MovieService } from '../../../core/services/movie.service';
import { MovieDetail } from '../../../core/models/movie.model';

@Component({
  selector: 'app-movie-details',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './movie-details.html',
  styleUrl: './movie-details.css'
})
export class MovieDetails implements OnInit {
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private movieService = inject(MovieService);

  movie = signal<MovieDetail | null>(null);
  isLoading = signal<boolean>(true);
  hoverRating = signal<number>(0);
  currentRating = signal<number>(0);
  hasRated = signal<boolean>(false); 

  ngOnInit() {
    const imdbId = this.route.snapshot.paramMap.get('imdbId');
    if (imdbId) {
      this.loadMovieDetails(imdbId);
    }
  }

  loadMovieDetails(imdbId: string) {
    this.isLoading.set(true);
    this.movieService.getMovieDetails(imdbId).subscribe({
      next: (res: any) => {
        this.movie.set(res);
        this.isLoading.set(false); 
        
        this.loadUserRating(imdbId);
      },
      error: (err: any) => {
        console.error('Error loading movie:', err);
        this.isLoading.set(false);
      }
    });
  }

  loadUserRating(imdbId: string) {
    this.movieService.getCurrentUserRating(imdbId).subscribe({
      next: (res) => {
        if (res.exists) {
          this.currentRating.set(res.rating);
          this.hasRated.set(true); 
        } else {
          this.currentRating.set(0);
          this.hasRated.set(false); 
        }
      },
      error: (err: any) => {
        console.error('Rating fetch error:', err);
      }
    });
  }

  onRate(star: number) {
    const imdbId = this.movie()?.imdbID; 

    if (!imdbId) {
      console.error('IMDb ID not found!');
      return;
    }

    this.movieService.rateMovie(imdbId, star).subscribe({
      next: () => {
        this.currentRating.set(star);
        this.hasRated.set(true); 
      },
      error: (err: any) => console.error('Rating failed', err)
    });
  }

  deleteMyRating() {
    const imdbId = this.movie()?.imdbID;
    if (imdbId) {
      this.movieService.deleteRating(imdbId).subscribe({
        next: () => {
          this.currentRating.set(0);
          this.hasRated.set(false);
          this.hoverRating.set(0);
        }
      });
    }
  }

  goBack() {
    this.router.navigate(['/home']);
  }
}