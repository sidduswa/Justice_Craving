import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { Cart, AddToCartRequest } from '../models/food.model';
import { ApiResponse } from '../models/api-response.model';

@Injectable({
    providedIn: 'root'
})
export class CartService {
    private http = inject(HttpClient);
    private readonly API_URL = 'http://localhost:8080/api/cart';

    private cartSubject = new BehaviorSubject<Cart | null>(null);
    public cart$ = this.cartSubject.asObservable();

    /**
     * Get current cart
     */
    getCart(): Observable<ApiResponse<Cart>> {
        return this.http.get<ApiResponse<Cart>>(this.API_URL).pipe(
            tap(response => {
                if (response.success && response.data) {
                    this.cartSubject.next(response.data);
                }
            })
        );
    }

    /**
     * Add item to cart
     */
    addToCart(request: AddToCartRequest): Observable<ApiResponse<Cart>> {
        return this.http.post<ApiResponse<Cart>>(`${this.API_URL}/add`, request).pipe(
            tap(response => {
                if (response.success && response.data) {
                    this.cartSubject.next(response.data);
                }
            })
        );
    }

    /**
     * Update cart item quantity
     */
    updateCartItemQuantity(cartItemId: number, quantity: number): Observable<ApiResponse<Cart>> {
        return this.http.put<ApiResponse<Cart>>(
            `${this.API_URL}/items/${cartItemId}?quantity=${quantity}`,
            {}
        ).pipe(
            tap(response => {
                if (response.success && response.data) {
                    this.cartSubject.next(response.data);
                }
            })
        );
    }

    /**
     * Remove item from cart
     */
    removeFromCart(cartItemId: number): Observable<ApiResponse<Cart>> {
        return this.http.delete<ApiResponse<Cart>>(`${this.API_URL}/items/${cartItemId}`).pipe(
            tap(response => {
                if (response.success && response.data) {
                    this.cartSubject.next(response.data);
                }
            })
        );
    }

    /**
     * Clear entire cart
     */
    clearCart(): Observable<ApiResponse<void>> {
        return this.http.delete<ApiResponse<void>>(`${this.API_URL}/clear`).pipe(
            tap(response => {
                if (response.success) {
                    this.cartSubject.next(null);
                }
            })
        );
    }

    /**
     * Get current cart value
     */
    getCurrentCart(): Cart | null {
        return this.cartSubject.value;
    }

    /**
     * Get cart item count
     */
    getCartItemCount(): number {
        const cart = this.cartSubject.value;
        return cart?.totalItems || 0;
    }
}
