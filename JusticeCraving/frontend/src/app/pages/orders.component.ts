import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { OrderService } from '../services/order.service';
import { Order, OrderStatus } from '../models/order.model';
import { LoadingSpinnerComponent } from '../components/shared/loading-spinner.component';

@Component({
    selector: 'app-orders',
    standalone: true,
    imports: [CommonModule, RouterLink, LoadingSpinnerComponent],
    templateUrl: './orders.component.html',
    styleUrls: ['./orders.component.scss'],})
export class OrdersComponent implements OnInit {
    orderService = inject(OrderService);

    orders: Order[] = [];
    loading = true;
    cancelling: number | null = null;

    ngOnInit() {
        this.loadOrders();
    }

    loadOrders() {
        this.orderService.getOrderHistory().subscribe({
            next: (response) => {
                if (response.success && response.data) {
                    this.orders = response.data;
                }
                this.loading = false;
            },
            error: () => {
                this.loading = false;
            }
        });
    }

    cancelOrder(orderId: number) {
        if (confirm('Are you sure you want to cancel this order?')) {
            this.cancelling = orderId;
            this.orderService.cancelOrder(orderId).subscribe({
                next: (response) => {
                    if (response.success) {
                        this.loadOrders();
                    }
                    this.cancelling = null;
                },
                error: () => {
                    this.cancelling = null;
                    alert('Failed to cancel order');
                }
            });
        }
    }

    getStatusText(status: OrderStatus): string {
        return this.orderService.getStatusText(status);
    }

    getStatusClass(status: OrderStatus): string {
        const baseClasses = 'badge ';
        const statusMap: Record<OrderStatus, string> = {
            [OrderStatus.PENDING]: 'bg-yellow-500/20 text-yellow-500',
            [OrderStatus.PLACED]: 'bg-blue-500/20 text-blue-500',
            [OrderStatus.PREPARING]: 'bg-purple-500/20 text-purple-500',
            [OrderStatus.OUT_FOR_DELIVERY]: 'bg-orange-500/20 text-orange-500',
            [OrderStatus.DELIVERED]: 'bg-green-500/20 text-green-500',
            [OrderStatus.CANCELLED]: 'bg-red-500/20 text-red-500'
        };
        return statusMap[status] || 'bg-gray-500/20 text-gray-500';
    }

    formatDate(date: Date): string {
        return new Date(date).toLocaleDateString('en-US', {
            year: 'numeric',
            month: 'long',
            day: 'numeric',
            hour: '2-digit',
            minute: '2-digit'
        });
    }
}
