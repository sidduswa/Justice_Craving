import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { Router } from '@angular/router';
import { AuthResponse, LoginRequest, RegisterRequest, User } from '../models/user.model';
import { ApiResponse } from '../models/api-response.model';

@Injectable({
    providedIn: 'root'
})
export class AuthService {
    private http = inject(HttpClient);
    private router = inject(Router);

    private readonly API_URL = 'http://localhost:8080/api/auth';
    private readonly TOKEN_KEY = 'jc_token';
    private readonly USER_KEY = 'jc_user';

    private currentUserSubject = new BehaviorSubject<User | null>(this.getUserFromStorage());
    public currentUser$ = this.currentUserSubject.asObservable();

    private isAuthenticatedSubject = new BehaviorSubject<boolean>(this.hasToken());
    public isAuthenticated$ = this.isAuthenticatedSubject.asObservable();

    /**
     * Register a new user
     */
    register(request: RegisterRequest): Observable<ApiResponse<AuthResponse>> {
        return this.http.post<ApiResponse<AuthResponse>>(`${this.API_URL}/register`, request)
            .pipe(
                tap(response => {
                    if (response.success && response.data) {
                        this.handleAuthSuccess(response.data);
                    }
                })
            );
    }

    /**
     * Login user
     */
    login(request: LoginRequest): Observable<ApiResponse<AuthResponse>> {
        return this.http.post<ApiResponse<AuthResponse>>(`${this.API_URL}/login`, request)
            .pipe(
                tap(response => {
                    if (response.success && response.data) {
                        this.handleAuthSuccess(response.data);
                    }
                })
            );
    }

    /**
     * Logout user
     */
    logout(): void {
        localStorage.removeItem(this.TOKEN_KEY);
        localStorage.removeItem(this.USER_KEY);
        this.currentUserSubject.next(null);
        this.isAuthenticatedSubject.next(false);
        this.router.navigate(['/login']);
    }

    /**
     * Get current user
     */
    getCurrentUser(): User | null {
        return this.currentUserSubject.value;
    }

    /**
     * Get auth token
     */
    getToken(): string | null {
        return localStorage.getItem(this.TOKEN_KEY);
    }

    /**
     * Check if user is authenticated
     */
    isAuthenticated(): boolean {
        return this.hasToken();
    }

    /**
     * Check if user is admin
     */
    isAdmin(): boolean {
        const user = this.getCurrentUser();
        return user?.role === 'ADMIN';
    }

    /**
     * Handle successful authentication
     */
    private handleAuthSuccess(authResponse: AuthResponse): void {
        // Save token
        localStorage.setItem(this.TOKEN_KEY, authResponse.token);

        // Create user object
        const user: User = {
            id: authResponse.id,
            username: authResponse.username,
            email: authResponse.email,
            fullName: authResponse.fullName,
            role: authResponse.role as 'USER' | 'ADMIN',
            isActive: true,
            createdAt: new Date()
        };

        // Save user
        localStorage.setItem(this.USER_KEY, JSON.stringify(user));
        this.currentUserSubject.next(user);
        this.isAuthenticatedSubject.next(true);
    }

    /**
     * Check if token exists
     */
    private hasToken(): boolean {
        return !!localStorage.getItem(this.TOKEN_KEY);
    }

    /**
     * Get user from localStorage
     */
    private getUserFromStorage(): User | null {
        const userJson = localStorage.getItem(this.USER_KEY);
        return userJson ? JSON.parse(userJson) : null;
    }
}
