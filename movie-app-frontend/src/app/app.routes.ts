import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard';
import { adminGuard } from './core/guards/admin.guard';

export const routes: Routes = [
  { 
    path: '', 
    redirectTo: 'login', 
    pathMatch: 'full' 
  },

  { 
    path: 'login', 
    loadComponent: () => import('./features/auth/login/login').then(m => m.Login) 
  },

  { 
    path: 'register', 
    loadComponent: () => import('./features/auth/register/register').then(m => m.Register) 
  },

  { 
    path: 'user', 
    canActivate: [authGuard, ], 
    loadComponent: () => import('./features/user/home/home').then(m => m.Home)
  },

  { 
    path: 'admin', 
    canActivate: [authGuard, adminGuard], 
    loadComponent: () => import('./features/admin/dashboard/dashboard').then(m => m.Dashboard),
    children: [
      {
        path: '',
        loadComponent: () => import('./features/admin/welcome/welcome').then(m => m.Welcome)
      },
      {
        path: 'users',
        loadComponent: () => import('./features/admin/manage-users/manage-users').then(m => m.ManageUsers)
      },
      {
        path: 'movies',
        loadComponent: () => import('./features/admin/manage-movies/manage-movies').then(m => m.ManageMovies)
      },
      {
        path: 'get-movies',
        loadComponent: () => import('./features/admin/get-movies/get-movies').then(m => m.GetMovies)
      }
    ]
  },

  { 
    path: 'movie/:imdbId',
    canActivate: [authGuard],
    loadComponent: () => import('./features/user/movie-details/movie-details').then(m => m.MovieDetails) 
  },
  { 
  path: 'home', 
  canActivate: [authGuard],
  loadComponent: () => import('./features/user/home/home').then(m => m.Home) 
  },
  { 
    path: '**', 
    redirectTo: 'login' 
  }
];