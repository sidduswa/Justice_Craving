import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { CartService } from '../services/cart.service';
import { OrderService } from '../services/order.service';
import { Cart } from '../models/food.model';
import { LoadingSpinnerComponent } from '../components/shared/loading-spinner.component';

@Component({
    selector: 'app-checkout',
    standalone: true,
    imports: [CommonModule, ReactiveFormsModule, LoadingSpinnerComponent],
    templateUrl: './checkout.component.html',
    styleUrls: ['./checkout.component.scss'],})
export class CheckoutComponent implements OnInit {
    private fb = inject(FormBuilder);
    private cartService = inject(CartService);
    private orderService = inject(OrderService);
    private router = inject(Router);

    cart: Cart | null = null;
    loading = true;
    placing = false;
    errorMessage = '';

    checkoutForm: FormGroup;

    constructor() {
        this.checkoutForm = this.fb.group({
            phoneNumber: ['', [Validators.required, Validators.pattern(/^[+]?[0-9]{10,15}$/)]],
            deliveryAddress: ['', Validators.required],
            notes: [''],
            couponCode: [''],
            paymentMethod: ['CASH_ON_DELIVERY', Validators.required]
        });
    }

    ngOnInit() {
        this.loadCart();
    }

    loadCart() {
        this.cartService.getCart().subscribe({
            next: (response) => {
                if (response.success && response.data) {
                    this.cart = response.data;
                }
                this.loading = false;
            },
            error: () => {
                this.loading = false;
            }
        });
    }

    placeOrder() {
        if (this.checkoutForm.valid && this.cart) {
            this.placing = true;
            this.errorMessage = '';

            this.orderService.placeOrder(this.checkoutForm.value).subscribe({
                next: (response) => {
                    this.placing = false;
                    if (response.success && response.data) {
                        alert('Order placed successfully!');
                        this.router.navigate(['/orders']);
                    }
                },
                error: (error) => {
                    this.placing = false;
                    this.errorMessage = error.error?.message || 'Failed to place order. Please try again.';
                }
            });
        }
    }

    getTotal(): string {
        if (!this.cart) return '0';
        const subtotal = this.cart.totalAmount;
        const delivery = 50;
        const tax = subtotal * 0.05;
        return (subtotal + delivery + tax).toFixed(2);
    }
}
