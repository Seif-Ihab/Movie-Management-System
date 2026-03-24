import { Injectable,inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { AuthResponse, RegisterRequest } from '../models/auth.model';


@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private baseUrl = 'http://localhost:8080/api/auth';
  private http = inject(HttpClient);

  login(username: string, password: string): Observable<AuthResponse> {
  return this.http.post<AuthResponse>(`${this.baseUrl}/login`, { username, password })
    .pipe(
      tap(res => {
        localStorage.setItem('token', res.token);
        localStorage.setItem('role', res.role); 
        localStorage.setItem('displayName', res.displayName);
        localStorage.setItem('userId', res.id.toString());
      })
    );
}

  register(data: RegisterRequest): Observable<any> {
    return this.http.post(`${this.baseUrl}/register`, data);
  }

  isLoggedIn(): boolean {
    return !!localStorage.getItem('token'); 
  }

  logout() {
    localStorage.clear(); 
  }

  getUserRole(): string | null {
    return localStorage.getItem('role');
  }

  getDisplayName(): string | null {
    return localStorage.getItem('displayName');
  }

  getUserId(): string | null {
    return localStorage.getItem('userId');
  }

}