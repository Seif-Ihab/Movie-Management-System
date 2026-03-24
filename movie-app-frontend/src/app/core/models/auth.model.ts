export interface RegisterRequest {
  username: string;
  password: string;
  email: string;
  displayName?: string; 
}

export interface AuthResponse {
  id: number;
  displayName: string;
  role: 'USER' | 'ADMIN';
  token: string;
}