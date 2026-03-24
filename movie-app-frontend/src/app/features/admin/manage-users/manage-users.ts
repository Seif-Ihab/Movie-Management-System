import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { UserService } from '../../../core/services/user.service';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-manage-users',
  imports: [CommonModule],
  templateUrl: './manage-users.html',
  styleUrl: './manage-users.css',
})
export class ManageUsers implements OnInit {

  private userService = inject(UserService);
  private authService = inject(AuthService); 
  currentUserId: number | null = null;
  users: any[] = [];

  ngOnInit() {
    const storedId = this.authService.getUserId();
    this.currentUserId = storedId ? Number(storedId) : null;
    this.loadUsers();
  }

  loadUsers() {
    this.userService.getAllUsers().subscribe({
      next: (data) => this.users = data,
      error: (err: any) => console.error('Error loading users', err)
    });
  }

  onDelete(id: number) {
  if (confirm('Are you sure you want to delete this user?')) {
    this.userService.deleteUser(id).subscribe({
      next: () => {
        this.users = this.users.filter(u => u.id !== id);
      },
      error: (err: any) => console.error('Delete failed', err)
    });
  }
}

toggleRole(user: any) {
  const newRole = user.role === 'ADMIN' ? 'USER' : 'ADMIN';
  const confirmMsg = `Are you sure you want to change ${user.username} to ${newRole}?`;

  if (confirm(confirmMsg)) {
    this.userService.changeRole(user.id, newRole).subscribe({
      next: () => {
        user.role = newRole;
      },
      error: (err) => alert('Failed to update role: ' + err.message)
    });
  }
}
}
