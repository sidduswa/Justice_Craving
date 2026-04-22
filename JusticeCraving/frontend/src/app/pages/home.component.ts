import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { FoodService } from '../services/food.service';
import { FoodCardComponent } from '../components/shared/food-card.component';
import { LoadingSpinnerComponent } from '../components/shared/loading-spinner.component';
import { catchError, map, startWith } from 'rxjs/operators';
import { of } from 'rxjs';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, RouterLink, FoodCardComponent, LoadingSpinnerComponent],
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss']
})
export class HomeComponent {
  private foodService = inject(FoodService);

  featuredItems$ = this.foodService.getFeaturedFoodItems().pipe(
    map(response => ({ data: response.data?.slice(0, 4) || [], loading: false, error: null })),
    catchError(error => of({ data: [], loading: false, error })),
    startWith({ data: [], loading: true, error: null })
  );

  categories$ = this.foodService.getAllCategories().pipe(
    map(response => ({ data: response.data?.slice(0, 6) || [], loading: false, error: null })),
    catchError(error => of({ data: [], loading: false, error })),
    startWith({ data: [], loading: true, error: null })
  );

  getCategoryEmoji(name: string): string {
    const emojiMap: Record<string, string> = {
      'Pizza': '🍕',
      'Burgers': '🍔',
      'Pasta': '🍝',
      'Desserts': '🍰',
      'Beverages': '🥤',
      'Salads': '🥗',
      'Asian': '🍜',
      'Mexican': '🌮',
      'Indian': '🍛',
      'Breakfast': '🍳'
    };
    return emojiMap[name] || '🍽️';
  }
}
