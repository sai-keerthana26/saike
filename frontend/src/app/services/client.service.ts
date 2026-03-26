import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { environment } from '../../environments/environment';
import { Client, RiskLevel } from '../models/client.model';

@Injectable({
  providedIn: 'root'
})
export class ClientService {
  private readonly baseUrl = `${environment.apiBaseUrl}/clients`;

  constructor(private readonly http: HttpClient) {}

  getClients(name?: string, riskLevel?: RiskLevel | ''): Observable<Client[]> {
    let params = new HttpParams();
    if (name?.trim()) {
      params = params.set('name', name.trim());
    }
    if (riskLevel) {
      params = params.set('riskLevel', riskLevel);
    }
    return this.http.get<Client[]>(this.baseUrl, { params });
  }

  getClientById(id: number): Observable<Client> {
    return this.http.get<Client>(`${this.baseUrl}/${id}`);
  }

  createClient(client: Client): Observable<Client> {
    return this.http.post<Client>(this.baseUrl, client);
  }

  updateClient(id: number, client: Client): Observable<Client> {
    return this.http.put<Client>(`${this.baseUrl}/${id}`, client);
  }

  deleteClient(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
