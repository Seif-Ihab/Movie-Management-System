import { Component, inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';
import { RegisterRequest } from '../../../core/models/auth.model';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './register.html',
  styleUrl: './register.css' 
})
export class Register implements OnInit {

  private authService = inject(AuthService);
  private router = inject(Router);

  errorMessage: string = '';
  successMessage: string = '';

  registerForm = new FormGroup({
    displayName: new FormControl('',{nonNullable : true}),
    username: new FormControl('', [Validators.required, Validators.minLength(3)]),
    email: new FormControl('', [Validators.required, Validators.email]),
    password: new FormControl('', [Validators.required, Validators.minLength(6)])
  });

  ngOnInit() {
    this.registerForm.valueChanges.subscribe(() => {
      this.errorMessage = '';
    });
  }

  onSubmit() {
    if (this.registerForm.invalid) {
      this.errorMessage = 'Please fill in all fields correctly.';
      return;
    }

  const payload = this.registerForm.getRawValue() as RegisterRequest;

  this.authService.register(payload).subscribe({
    next: (res) => {
      this.successMessage = 'Registration successful!';
      this.errorMessage = '';
      setTimeout(() => this.router.navigate(['/login']), 2000);
    },
    error: (err) => {
      if (typeof err.error === 'string') {
        this.errorMessage = err.error;
      } 
      else if (err.error && err.error.message) {
        this.errorMessage = err.error.message;
      } 
      else {
        this.errorMessage = 'Something went wrong: ' + (err.statusText || 'Unknown Error');
      }
      this.successMessage = '';
    }
  });
}

  toLogin() {
    this.router.navigate(['/login']);
  }
}