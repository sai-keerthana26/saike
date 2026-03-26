export type RiskLevel = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Client {
  id?: number;
  name: string;
  age: number;
  income: number;
  investmentAmount: number;
  riskPreference: string;
  riskLevel?: RiskLevel;
}
