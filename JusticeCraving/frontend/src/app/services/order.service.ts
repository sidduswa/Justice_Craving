import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Order, PlaceOrderRequest, OrderStatus } from '../models/order.model';
import { ApiResponse } from '../models/api-response.model';

@Injectable({
    providedIn: 'root'
})
export class OrderService {
    private http = inject(HttpClient);
    private readonly API_URL = 'http://localhost:8080/api/orders';

    /**
     * Place a new order
     */
    placeOrder(request: PlaceOrderRequest): Observable<ApiResponse<Order>> {
        return this.http.post<ApiResponse<Order>>(this.API_URL, request);
    }

    /**
     * Get order history
     */
    getOrderHistory(): Observable<ApiResponse<Order[]>> {
        return this.http.get<ApiResponse<Order[]>>(this.API_URL);
    }

    /**
     * Get order by ID
     */
    getOrderById(id: number): Observable<ApiResponse<Order>> {
        return this.http.get<ApiResponse<Order>>(`${this.API_URL}/${id}`);
    }

    /**
     * Get order by order number
     */
    getOrderByOrderNumber(orderNumber: string): Observable<ApiResponse<Order>> {
        return this.http.get<ApiResponse<Order>>(`${this.API_URL}/number/${orderNumber}`);
    }

    /**
     * Cancel order
     */
    cancelOrder(id: number): Observable<ApiResponse<Order>> {
        return this.http.patch<ApiResponse<Order>>(`${this.API_URL}/${id}/cancel`, {});
    }

    /**
     * Get order status display text
     */
    getStatusText(status: OrderStatus): string {
        const statusMap: Record<OrderStatus, string> = {
            [OrderStatus.PENDING]: 'Pending',
            [OrderStatus.PLACED]: 'Order Placed',
            [OrderStatus.PREPARING]: 'Preparing',
            [OrderStatus.OUT_FOR_DELIVERY]: 'Out for Delivery',
            [OrderStatus.DELIVERED]: 'Delivered',
            [OrderStatus.CANCELLED]: 'Cancelled'
        };
        return statusMap[status] || status;
    }

    /**
     * Get order status color class
     */
    getStatusColorClass(status: OrderStatus): string {
        const colorMap: Record<OrderStatus, string> = {
            [OrderStatus.PENDING]: 'text-yellow-500',
            [OrderStatus.PLACED]: 'text-blue-500',
            [OrderStatus.PREPARING]: 'text-purple-500',
            [OrderStatus.OUT_FOR_DELIVERY]: 'text-orange-500',
            [OrderStatus.DELIVERED]: 'text-green-500',
            [OrderStatus.CANCELLED]: 'text-red-500'
        };
        return colorMap[status] || 'text-gray-500';
    }
}
