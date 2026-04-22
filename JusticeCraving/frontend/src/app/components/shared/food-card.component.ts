import { Component, Input, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { FoodItem } from '../../models/food.model';
import { CartService } from '../../services/cart.service';
import { AuthService } from '../../services/auth.service';
import { finalize } from 'rxjs/operators';

@Component({
  selector: 'app-food-card',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './food-card.component.html',
  styleUrls: ['./food-card.component.scss']
})
export class FoodCardComponent {
  @Input({ required: true }) foodItem!: FoodItem;

  private cartService = inject(CartService);
  private authService = inject(AuthService);
  private router = inject(Router);

  Math = Math;
  adding = signal(false);

  getDiscountedPrice(): number {
    if (this.foodItem.discountPercentage > 0) {
      const discount = this.foodItem.price * (this.foodItem.discountPercentage / 100);
      return this.foodItem.price - discount;
    }
    return this.foodItem.price;
  }

  addToCart() {
    if (!this.authService.isAuthenticated()) {
      this.router.navigate(['/login']);
      return;
    }

    this.adding.set(true);
    this.cartService.addToCart({
      foodItemId: this.foodItem.id,
      quantity: 1
    }).pipe(
      finalize(() => this.adding.set(false))
    ).subscribe({
      error: () => alert('Failed to add item to cart')
    });
  }
}
