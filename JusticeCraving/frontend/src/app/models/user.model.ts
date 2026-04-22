export interface User {
    id: number;
    username: string;
    email: string;
    fullName: string;
    phoneNumber?: string;
    address?: string;
    role: 'USER' | 'ADMIN';
    isActive: boolean;
    createdAt: Date;
}

export interface AuthResponse {
    token: string;
    type: string;
    id: number;
    username: string;
    email: string;
    fullName: string;
    role: string;
    message: string;
}

export interface LoginRequest {
    usernameOrEmail: string;
    password: string;
}

export interface RegisterRequest {
    username: string;
    email: string;
    password: string;
    fullName: string;
    phoneNumber?: string;
    address?: string;
}
