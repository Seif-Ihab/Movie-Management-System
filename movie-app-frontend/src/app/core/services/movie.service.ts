import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Movie, MovieResponse, RatingResponse } from '../models/movie.model';

@Injectable({
  providedIn: 'root'
})
export class MovieService {
  private http = inject(HttpClient);
  
  private movieUrl = 'http://localhost:8080/api/movies'; 
  private rateUrl = 'http://localhost:8080/api/rates';
  private favUrl = 'http://localhost:8080/api/favorites';

  // ==================== 1. Movie Methods (User) ====================

  // عرض كل الأفلام مع Pagination
  getAllMovies(page: number = 0, size: number = 9): Observable<MovieResponse> {
    const params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());
    
    return this.http.get<MovieResponse>(this.movieUrl, { params });
  }

  // البحث بـ Title أو Year
  searchMovies(title?: string, year?: string, page: number = 0, size: number = 9): Observable<MovieResponse> {
    let params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());

    if (title) params = params.set('title', title);
    if (year) params = params.set('year', year);

    return this.http.get<MovieResponse>(`${this.movieUrl}/user/search`, { params });
  }

  // الحصول على بيانات الفيلم من الداتابيز بـ imdbId
  getMovieFromDb(imdbId: string): Observable<Movie> {
    return this.http.get<Movie>(`${this.movieUrl}/user/${imdbId}`);
  }

  // الحصول على تفاصيل الفيلم الكاملة (غالباً من OMDB عبر الباك-إند)
  getMovieDetails(imdbId: string): Observable<any> {
    return this.http.get(`${this.movieUrl}/${imdbId}`);
  }

  // ==================== 2. Rating Methods ====================

  // إضافة أو تحديث تقييم
  rateMovie(imdbId: string, rating: number): Observable<string> {
    return this.http.post(this.rateUrl, { imdbId, rating }, { responseType: 'text' });
  }

  // حذف تقييم
  deleteRating(imdbId: string): Observable<void> {
    return this.http.delete<void>(`${this.rateUrl}/${imdbId}`);
  }

  // الحصول على تقييم اليوزر الحالي للفيلم
  getCurrentUserRating(imdbId: string): Observable<RatingResponse> {
    return this.http.get<RatingResponse>(`${this.rateUrl}/${imdbId}`);
  }

  // ==================== 3. Favorite Methods ====================

  addFavorite(imdbId: string): Observable<any> {
    return this.http.post(`${this.favUrl}/${imdbId}`, {});
  }

  removeFavorite(imdbId: string): Observable<any> {
    return this.http.delete(`${this.favUrl}/${imdbId}`);
  }

  getFavorites(page: number = 0, size: number = 5): Observable<MovieResponse> {
    const params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());
    
    return this.http.get<MovieResponse>(this.favUrl, { params });
  }

  // ==================== 4. Admin Methods ====================

  // إضافة أفلام بالـ IDs
  adminImportByIds(imdbIds: string[]): Observable<any> {
    return this.http.post(`${this.movieUrl}/admin/imdb`, imdbIds);
  }

  // إضافة ميثود الـ Admin للبحث بالاسم والتاريخ
  adminImportByTitles(movieList: { title: string, year: string }[]): Observable<any> {
    return this.http.post(`${this.movieUrl}/admin/title`, movieList);
  }

  // مسح أفلام من الداتابيز
  adminDeleteMovies(imdbIds: string[]): Observable<any> {
  return this.http.request('delete', `${this.movieUrl}/admin`, {
    body: imdbIds,
    responseType: 'text' // السطر ده هو اللي هيحل المشكلة
  });
  }
}