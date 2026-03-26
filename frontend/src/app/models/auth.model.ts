export interface AuthRequest {
  email: string;
  password: string;
}

export interface SignupRequest extends AuthRequest {
  fullName: string;
}

export interface AuthResponse {
  token: string;
  advisorName: string;
  advisorEmail: string;
}
