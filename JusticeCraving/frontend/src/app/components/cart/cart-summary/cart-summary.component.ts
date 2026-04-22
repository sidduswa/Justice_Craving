import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Cart } from '../../../models/food.model';

@Component({
  selector: 'app-cart-summary',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './cart-summary.component.html',
  styleUrls: ['./cart-summary.component.scss']
})
export class CartSummaryComponent {
  @Input() cart!: Cart;
  @Input() deliveryFee: number = 50;
  @Input() taxRate: number = 0.05;

  get tax(): number {
    return this.cart?.totalAmount * this.taxRate || 0;
  }

  get total(): number {
    return (this.cart?.totalAmount || 0) + this.deliveryFee + this.tax;
  }
}
