import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../services/auth.service'; 

export const adminGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);
  const authService = inject(AuthService); 

  const role = authService.getUserRole(); 
  const token = localStorage.getItem('token');

  if (token && role === 'ADMIN') {
    return true;
  } else {
    return router.parseUrl('/home'); 
  }
};