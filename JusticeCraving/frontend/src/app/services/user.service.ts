import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { User } from '../models/user.model';
import { ApiResponse } from '../models/api-response.model';

@Injectable({
    providedIn: 'root'
})
export class UserService {
    private http = inject(HttpClient);
    private readonly API_URL = 'http://localhost:8080/api/users';

    /**
     * Get current user profile
     */
    getProfile(): Observable<ApiResponse<User>> {
        return this.http.get<ApiResponse<User>>(`${this.API_URL}/profile`);
    }

    /**
     * Update profile
     */
    updateProfile(fullName?: string, phoneNumber?: string, address?: string): Observable<ApiResponse<User>> {
        const params: any = {};
        if (fullName) params.fullName = fullName;
        if (phoneNumber) params.phoneNumber = phoneNumber;
        if (address) params.address = address;

        return this.http.put<ApiResponse<User>>(`${this.API_URL}/profile`, null, { params });
    }

    /**
     * Change password
     */
    changePassword(currentPassword: string, newPassword: string): Observable<ApiResponse<void>> {
        return this.http.put<ApiResponse<void>>(
            `${this.API_URL}/change-password`,
            null,
            {
                params: {
                    currentPassword,
                    newPassword
                }
            }
        );
    }
}
