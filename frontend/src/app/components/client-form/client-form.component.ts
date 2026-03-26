import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';

import { Client } from '../../models/client.model';
import { ClientService } from '../../services/client.service';

@Component({
  selector: 'app-client-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './client-form.component.html',
  styleUrl: './client-form.component.css'
})
export class ClientFormComponent implements OnInit {
  clientId?: number;
  submitting = false;
  errorMessage = '';

  clientForm = this.formBuilder.group({
    name: ['', [Validators.required]],
    age: [null as number | null, [Validators.required, Validators.min(19)]],
    income: [null as number | null, [Validators.required, Validators.min(0.01)]],
    investmentAmount: [null as number | null, [Validators.required, Validators.min(0.01)]],
    riskPreference: ['', [Validators.required]]
  });

  constructor(
    private readonly formBuilder: FormBuilder,
    private readonly clientService: ClientService,
    private readonly route: ActivatedRoute,
    private readonly router: Router
  ) {}

  private resolveApiError(error: any, fallback: string): string {
    return error?.error?.message ?? fallback;
  }

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.clientId = Number(idParam);
      this.clientService.getClientById(this.clientId).subscribe({
        next: (client) => this.clientForm.patchValue(client),
        error: () => (this.errorMessage = 'Failed to load client data.')
      });
    }
  }

  get isEditMode(): boolean {
    return !!this.clientId;
  }

  submit(): void {
    this.clientForm.markAllAsTouched();
    if (this.clientForm.invalid) {
      return;
    }

    this.submitting = true;
    this.errorMessage = '';
    const payload: Client = {
      name: this.clientForm.controls.name.value ?? '',
      age: this.clientForm.controls.age.value ?? 0,
      income: this.clientForm.controls.income.value ?? 0,
      investmentAmount: this.clientForm.controls.investmentAmount.value ?? 0,
      riskPreference: this.clientForm.controls.riskPreference.value ?? ''
    };

    if (this.isEditMode && this.clientId) {
      this.clientService.updateClient(this.clientId, payload).subscribe({
        next: () => this.router.navigate(['/clients']),
        error: (error) => {
          this.errorMessage = this.resolveApiError(error, 'Update failed.');
          this.submitting = false;
        }
      });
      return;
    }

    this.clientService.createClient(payload).subscribe({
      next: () => this.router.navigate(['/clients']),
      error: (error) => {
        this.errorMessage = this.resolveApiError(error, 'Create failed.');
        this.submitting = false;
      }
    });
  }
}
