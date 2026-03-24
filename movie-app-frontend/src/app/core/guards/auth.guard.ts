import { inject } from '@angular/core';
import { CanActivateFn, Router, UrlTree } from '@angular/router';

export const authGuard: CanActivateFn = (route, state): boolean | UrlTree => {
  const router = inject(Router);
  const token = localStorage.getItem('token');

  if (token && token.length > 10) { 
    return true; 
  } else {
    return router.parseUrl('/login');
  }
};