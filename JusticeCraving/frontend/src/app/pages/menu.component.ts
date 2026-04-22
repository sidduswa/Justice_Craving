import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { FoodService } from '../services/food.service';
import { FoodItem, Category } from '../models/food.model';
import { FoodCardComponent } from '../components/shared/food-card.component';
import { LoadingSpinnerComponent } from '../components/shared/loading-spinner.component';

@Component({
  selector: 'app-menu',
  standalone: true,
  imports: [CommonModule, FormsModule, FoodCardComponent, LoadingSpinnerComponent],
  templateUrl: './menu.component.html',
    styleUrls: ['./menu.component.scss'],})
export class MenuComponent implements OnInit {
  foodService = inject(FoodService);
  route = inject(ActivatedRoute);

  masterFoodItems: FoodItem[] = []; // Cache all items here
  filteredItems: FoodItem[] = []; // Display this list
  categories: Category[] = [];
  loading = true;

  searchQuery = '';
  selectedCategoryId: number | null = null;
  dietaryFilter: 'all' | 'vegetarian' | 'vegan' = 'all';
  filterMode: 'all' | 'featured' | 'topRated' = 'all';

  ngOnInit() {
    this.loadCategories();
    this.loadFoodItems();

    // Check for category query param
    this.route.queryParams.subscribe(params => {
      if (params['category']) {
        this.selectedCategoryId = +params['category'];
        // We don't call onFilterChange here directly because loadFoodItems might not be done
        // applyFilters will handle it once data is loaded
      }
    });
  }

  loadCategories() {
    this.foodService.getAllCategories().subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.categories = response.data;
        }
      }
    });
  }

  loadFoodItems() {
    this.loading = true;
    this.foodService.getAllFoodItems().subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.masterFoodItems = response.data;
          this.applyFilters();
        }
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }

  onSearch() {
    this.applyFilters();
  }

  onFilterChange() {
    // When changing manual filters (Category/Dietary), we usually want to search within 'All' mode
    // unless the user explicitly wants to filter within 'Featured'. 
    // For simplicity and standard UX, let's keep the current mode but re-apply.
    this.applyFilters();
  }

  showFeatured() {
    this.filterMode = 'featured';
    this.applyFilters();
  }

  showTopRated() {
    this.filterMode = 'topRated';
    this.applyFilters();
  }

  resetFilters() {
    this.searchQuery = '';
    this.selectedCategoryId = null;
    this.dietaryFilter = 'all';
    this.filterMode = 'all';
    this.applyFilters();
  }

  applyFilters() {
    let items = [...this.masterFoodItems];

    // 1. Search Filter
    if (this.searchQuery.trim()) {
      const query = this.searchQuery.toLowerCase().trim();
      items = items.filter(item =>
        item.name.toLowerCase().includes(query) ||
        item.description.toLowerCase().includes(query)
      );
    }

    // 2. Mode Filter (Featured / Top Rated)
    if (this.filterMode === 'featured') {
      items = items.filter(item => item.isFeatured);
    } else if (this.filterMode === 'topRated') {
      // Sort by rating desc, take top 10? Or just filter high rated?
      // Let's filter items with rating >= 4.5 and sort
      items = items.filter(item => item.averageRating >= 4.0)
        .sort((a, b) => b.averageRating - a.averageRating);
    }

    // 3. Category Filter
    if (this.selectedCategoryId) {
      items = items.filter(item => item.category.id === this.selectedCategoryId);
    }

    // 4. Dietary Filter
    if (this.dietaryFilter === 'vegetarian') {
      items = items.filter(item => item.isVegetarian);
    } else if (this.dietaryFilter === 'vegan') {
      items = items.filter(item => item.isVegan);
    }

    this.filteredItems = items;
  }
}
