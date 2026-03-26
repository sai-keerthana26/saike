import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  errorMessage = '';
  submitting = false;

  loginForm = this.formBuilder.group({
    email: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required]]
  });

  constructor(
    private readonly formBuilder: FormBuilder,
    private readonly authService: AuthService,
    private readonly router: Router
  ) {}

  submit(): void {
    this.loginForm.markAllAsTouched();
    if (this.loginForm.invalid) {
      return;
    }

    this.submitting = true;
    this.errorMessage = '';
    this.authService
      .login({
        email: this.loginForm.controls.email.value ?? '',
        password: this.loginForm.controls.password.value ?? ''
      })
      .subscribe({
        next: () => this.router.navigate(['/clients']),
        error: (error) => {
          this.errorMessage = error?.error?.message ?? 'Login failed.';
          this.submitting = false;
        }
      });
  }
}
