import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../../core/services/auth.service';
import { StatsResponse } from '../../../core/models/stats.model';
import { UserService } from '../../../core/services/user.service';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-welcome',
  standalone: true,
  imports: [CommonModule, RouterLink], 
  templateUrl: './welcome.html',
  styleUrl: './welcome.css',
})
export class Welcome implements OnInit {
  authService = inject(AuthService);
  userServices = inject(UserService);
  adminName = this.authService.getDisplayName();

  stats = [
    { label: 'Total Users', value: '0', icon: '👥', color: '#4e73df' },
    { label: 'Total Movies', value: '0', icon: '🎬', color: '#1cc88a' },
    { label: 'Total Reviews', value: '0', icon: '⭐', color: '#36b9cc' },
    { label: 'New Today', value: '0', icon: '📈', color: '#f6c23e' }
  ];

  ngOnInit(): void {
    this.loadRealStats();
  }

  loadRealStats() {
    this.userServices.getStats().subscribe({
      next: (data: StatsResponse) => {
        this.stats[0].value = data.totalUsers.toString();
        this.stats[1].value = data.totalMovies.toString();
        this.stats[2].value = data.totalReviews.toString(); 
        this.stats[3].value = data.newToday.toString();
      },
      error: (err: any) => console.error('can not get stats', err)
    });
  }
}