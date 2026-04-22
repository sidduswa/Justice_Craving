import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { CartService } from '../services/cart.service';
import { CartItem } from '../models/food.model';
import { LoadingSpinnerComponent } from '../components/shared/loading-spinner.component';
import { CartItemComponent } from '../components/cart/cart-item/cart-item.component';
import { CartSummaryComponent } from '../components/cart/cart-summary/cart-summary.component';
import { finalize } from 'rxjs/operators';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [
    CommonModule, 
    RouterLink, 
    LoadingSpinnerComponent, 
    CartItemComponent, 
    CartSummaryComponent
  ],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.scss']
})
export class CartComponent implements OnInit {
  private cartService = inject(CartService);
  
  // Public observable for the template async pipe
  cart$ = this.cartService.cart$;
  
  // UI States using signals for better change detection performance
  loading = signal(true);
  updatingItem = signal<number | null>(null);
  clearing = signal(false);

  ngOnInit() {
    this.loadCart();
  }

  loadCart() {
    this.cartService.getCart().pipe(
      finalize(() => this.loading.set(false))
    ).subscribe();
  }

  incrementQuantity(item: CartItem) {
    this.updatingItem.set(item.id);
    this.cartService.updateCartItemQuantity(item.id, item.quantity + 1).pipe(
      finalize(() => this.updatingItem.set(null))
    ).subscribe();
  }

  decrementQuantity(item: CartItem) {
    if (item.quantity > 1) {
      this.updatingItem.set(item.id);
      this.cartService.updateCartItemQuantity(item.id, item.quantity - 1).pipe(
        finalize(() => this.updatingItem.set(null))
      ).subscribe();
    } else {
      this.removeItem(item);
    }
  }

  removeItem(item: CartItem) {
    if (confirm('Remove this item from cart?')) {
      this.updatingItem.set(item.id);
      this.cartService.removeFromCart(item.id).pipe(
        finalize(() => this.updatingItem.set(null))
      ).subscribe();
    }
  }

  clearCart() {
    if (confirm('Clear all items from cart?')) {
      this.clearing.set(true);
      this.cartService.clearCart().pipe(
        finalize(() => this.clearing.set(false))
      ).subscribe();
    }
  }
}
