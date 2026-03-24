export interface Movie {
  id: number;
  title: string;
  year: string;
  imdbId: string;
  actors: string;
  plot: string;
  imdbRating: string;
  poster: string;
  type: string;
  favorite?: boolean;
}

export interface MovieDetail {
  id: number;
  Title: string;
  Year: string;
  imdbID: string;
  Actors: string;
  Plot: string;
  ImdbRating: string;
  Poster: string;
  Type: string;
  Favorite?: boolean;
  Genre?: string;
  Director?: string;
  Runtime?: string;
  Rated?: string;
  Awards?: string;
}

export interface MovieResponse {
  content: Movie[]; 
  totalPages: number;
  totalElements: number; 
  size: number;
  number: number; 
}

export interface RatingResponse {
  rating: number;
  exists: boolean;
}