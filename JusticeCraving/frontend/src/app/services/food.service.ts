import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { FoodItem, Category } from '../models/food.model';
import { ApiResponse } from '../models/api-response.model';

@Injectable({
    providedIn: 'root'
})
export class FoodService {
    private http = inject(HttpClient);
    private readonly API_URL = 'http://localhost:8080/api';

    /**
     * Get all available food items
     */
    getAllFoodItems(): Observable<ApiResponse<FoodItem[]>> {
        return this.http.get<ApiResponse<FoodItem[]>>(`${this.API_URL}/food-items`);
    }

    /**
     * Get food item by ID
     */
    getFoodItemById(id: number): Observable<ApiResponse<FoodItem>> {
        return this.http.get<ApiResponse<FoodItem>>(`${this.API_URL}/food-items/${id}`);
    }

    /**
     * Get food items by category
     */
    getFoodItemsByCategory(categoryId: number): Observable<ApiResponse<FoodItem[]>> {
        return this.http.get<ApiResponse<FoodItem[]>>(`${this.API_URL}/food-items/category/${categoryId}`);
    }

    /**
     * Get featured food items
     */
    getFeaturedFoodItems(): Observable<ApiResponse<FoodItem[]>> {
        return this.http.get<ApiResponse<FoodItem[]>>(`${this.API_URL}/food-items/featured`);
    }

    /**
     * Search food items
     */
    searchFoodItems(query: string): Observable<ApiResponse<FoodItem[]>> {
        return this.http.get<ApiResponse<FoodItem[]>>(`${this.API_URL}/food-items/search?query=${query}`);
    }

    /**
     * Get vegetarian food items
     */
    getVegetarianFoodItems(): Observable<ApiResponse<FoodItem[]>> {
        return this.http.get<ApiResponse<FoodItem[]>>(`${this.API_URL}/food-items/vegetarian`);
    }

    /**
     * Get top rated food items
     */
    getTopRatedFoodItems(): Observable<ApiResponse<FoodItem[]>> {
        return this.http.get<ApiResponse<FoodItem[]>>(`${this.API_URL}/food-items/top-rated`);
    }

    /**
     * Get all categories
     */
    getAllCategories(): Observable<ApiResponse<Category[]>> {
        return this.http.get<ApiResponse<Category[]>>(`${this.API_URL}/categories`);
    }

    /**
     * Get category by ID
     */
    getCategoryById(id: number): Observable<ApiResponse<Category>> {
        return this.http.get<ApiResponse<Category>>(`${this.API_URL}/categories/${id}`);
    }
}
