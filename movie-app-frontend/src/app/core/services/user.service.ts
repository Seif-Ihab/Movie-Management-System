 import { inject, Injectable } from '@angular/core';
import { StatsResponse } from '../models/stats.model';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
 
 @Injectable({
  providedIn: 'root'
})
export class UserService {

    private baseUrl = 'http://localhost:8080/api/users';
    private http = inject(HttpClient);


  getAllUsers(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}`);
  }

  deleteUser(id: number): Observable<string> {
    return this.http.delete(`${this.baseUrl}/${id}`, { responseType: 'text' });
  }

  changeRole(id: number, role: string): Observable<string> {
  return this.http.put(`${this.baseUrl}/${id}/role?role=${role}`, {}, { responseType: 'text' });
}

 getStats(): Observable<StatsResponse> {
    return this.http.get<StatsResponse>(`${this.baseUrl}/stats`);
  }
}