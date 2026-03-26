import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

import { Client, RiskLevel } from '../../models/client.model';
import { ClientService } from '../../services/client.service';

@Component({
  selector: 'app-client-list',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './client-list.component.html',
  styleUrl: './client-list.component.css'
})
export class ClientListComponent implements OnInit {
  clients: Client[] = [];
  searchName = '';
  riskLevel: RiskLevel | '' = '';
  loading = false;
  errorMessage = '';

  constructor(private readonly clientService: ClientService) {}

  private resolveApiError(error: any, fallback: string): string {
    return error?.error?.message ?? fallback;
  }

  ngOnInit(): void {
    this.loadClients();
  }

  loadClients(): void {
    this.loading = true;
    this.errorMessage = '';
    this.clientService.getClients(this.searchName, this.riskLevel).subscribe({
      next: (data) => {
        this.clients = data;
        this.loading = false;
      },
      error: (error) => {
        this.errorMessage = this.resolveApiError(error, 'Failed to load clients.');
        this.loading = false;
      }
    });
  }

  clearFilters(): void {
    this.searchName = '';
    this.riskLevel = '';
    this.loadClients();
  }

  deleteClient(id?: number): void {
    if (!id) {
      return;
    }
    const confirmDelete = window.confirm('Are you sure you want to delete this client?');
    if (!confirmDelete) {
      return;
    }
    this.clientService.deleteClient(id).subscribe({
      next: () => this.loadClients(),
      error: (error) => (this.errorMessage = this.resolveApiError(error, 'Delete failed.'))
    });
  }
}
