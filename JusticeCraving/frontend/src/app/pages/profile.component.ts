import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../services/auth.service';
import { UserService } from '../services/user.service';
import { User } from '../models/user.model';
import { LoadingSpinnerComponent } from '../components/shared/loading-spinner.component';

@Component({
    selector: 'app-profile',
    standalone: true,
    imports: [CommonModule, ReactiveFormsModule, LoadingSpinnerComponent],
    templateUrl: './profile.component.html',
    styleUrls: ['./profile.component.scss'],})
export class ProfileComponent implements OnInit {
    private fb = inject(FormBuilder);
    private authService = inject(AuthService);
    private userService = inject(UserService);

    user: User | null = null;
    loading = true;

    profileForm: FormGroup;
    passwordForm: FormGroup;

    updatingProfile = false;
    changingPassword = false;

    updateMessage = '';
    updateError = '';
    passwordMessage = '';
    passwordError = '';

    constructor() {
        this.profileForm = this.fb.group({
            fullName: [''],
            phoneNumber: [''],
            address: ['']
        });

        this.passwordForm = this.fb.group({
            currentPassword: ['', Validators.required],
            newPassword: ['', [Validators.required, Validators.minLength(6)]]
        });
    }

    ngOnInit() {
        this.loadProfile();
    }

    loadProfile() {
        this.user = this.authService.getCurrentUser();
        if (this.user) {
            this.profileForm.patchValue({
                fullName: this.user.fullName,
                phoneNumber: this.user.phoneNumber,
                address: this.user.address
            });
        }
        this.loading = false;
    }

    updateProfile() {
        if (this.profileForm.valid) {
            this.updatingProfile = true;
            this.updateMessage = '';
            this.updateError = '';

            const { fullName, phoneNumber, address } = this.profileForm.value;

            this.userService.updateProfile(fullName, phoneNumber, address).subscribe({
                next: (response) => {
                    this.updatingProfile = false;
                    if (response.success) {
                        this.updateMessage = 'Profile updated successfully!';
                        setTimeout(() => this.updateMessage = '', 3000);
                        this.loadProfile();
                    }
                },
                error: (error) => {
                    this.updatingProfile = false;
                    this.updateError = error.error?.message || 'Failed to update profile';
                }
            });
        }
    }

    changePassword() {
        if (this.passwordForm.valid) {
            this.changingPassword = true;
            this.passwordMessage = '';
            this.passwordError = '';

            const { currentPassword, newPassword } = this.passwordForm.value;

            this.userService.changePassword(currentPassword, newPassword).subscribe({
                next: (response) => {
                    this.changingPassword = false;
                    if (response.success) {
                        this.passwordMessage = 'Password changed successfully!';
                        this.passwordForm.reset();
                        setTimeout(() => this.passwordMessage = '', 3000);
                    }
                },
                error: (error) => {
                    this.changingPassword = false;
                    this.passwordError = error.error?.message || 'Failed to change password';
                }
            });
        }
    }

    logout() {
        this.authService.logout();
    }

    formatDate(date: Date): string {
        return new Date(date).toLocaleDateString('en-US', {
            year: 'numeric',
            month: 'long',
            day: 'numeric'
        });
    }
}
