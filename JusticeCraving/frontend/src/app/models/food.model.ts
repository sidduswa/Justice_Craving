export interface FoodItem {
    id: number;
    name: string;
    description: string;
    price: number;
    imageUrl?: string;
    category: Category;
    isAvailable: boolean;
    isVegetarian: boolean;
    isVegan: boolean;
    isSpicy: boolean;
    preparationTimeMinutes?: number;
    calories?: number;
    averageRating: number;
    totalReviews: number;
    isFeatured: boolean;
    discountPercentage: number;
    createdAt: Date;
}

export interface Category {
    id: number;
    name: string;
    description?: string;
    imageUrl?: string;
    displayOrder: number;
    isActive: boolean;
}

export interface Cart {
    id: number;
    user: any;
    items: CartItem[];
    totalAmount: number;
    totalItems: number;
}

export interface CartItem {
    id: number;
    foodItem: FoodItem;
    quantity: number;
    price: number;
    subtotal: number;
}

export interface AddToCartRequest {
    foodItemId: number;
    quantity: number;
}
