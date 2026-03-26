import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-signup',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './signup.component.html',
  styleUrl: './signup.component.css'
})
export class SignupComponent {
  errorMessage = '';
  submitting = false;

  signupForm = this.formBuilder.group({
    fullName: ['', [Validators.required]],
    email: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required, Validators.minLength(6)]]
  });

  constructor(
    private readonly formBuilder: FormBuilder,
    private readonly authService: AuthService,
    private readonly router: Router
  ) {}

  submit(): void {
    this.signupForm.markAllAsTouched();
    if (this.signupForm.invalid) {
      return;
    }

    this.submitting = true;
    this.errorMessage = '';
    this.authService
      .signup({
        fullName: this.signupForm.controls.fullName.value ?? '',
        email: this.signupForm.controls.email.value ?? '',
        password: this.signupForm.controls.password.value ?? ''
      })
      .subscribe({
        next: () => this.router.navigate(['/clients']),
        error: (error) => {
          this.errorMessage = error?.error?.message ?? 'Signup failed.';
          this.submitting = false;
        }
      });
  }
}
