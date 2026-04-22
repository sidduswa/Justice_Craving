import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CartItem } from '../../../models/food.model';

@Component({
  selector: 'app-cart-item',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './cart-item.component.html',
  styleUrls: ['./cart-item.component.scss']
})
export class CartItemComponent {
  @Input() item!: CartItem;
  @Input() disabled: boolean = false;

  @Output() increment = new EventEmitter<CartItem>();
  @Output() decrement = new EventEmitter<CartItem>();
  @Output() remove = new EventEmitter<CartItem>();

  onIncrement() {
    this.increment.emit(this.item);
  }

  onDecrement() {
    this.decrement.emit(this.item);
  }

  onRemove() {
    this.remove.emit(this.item);
  }
}
