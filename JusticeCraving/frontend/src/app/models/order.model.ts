export interface Order {
    id: number;
    orderNumber: string;
    user: any;
    items: OrderItem[];
    status: OrderStatus;
    subtotal: number;
    discountAmount: number;
    deliveryFee: number;
    taxAmount: number;
    totalAmount: number;
    deliveryAddress: string;
    phoneNumber: string;
    notes?: string;
    estimatedDeliveryTimeMinutes?: number;
    payment?: Payment;
    createdAt: Date;
}

export interface OrderItem {
    id: number;
    foodItemName: string;
    quantity: number;
    price: number;
    subtotal: number;
}

export interface PlaceOrderRequest {
    deliveryAddress: string;
    phoneNumber: string;
    notes?: string;
    couponCode?: string;
    paymentMethod: string;
}

export enum OrderStatus {
    PENDING = 'PENDING',
    PLACED = 'PLACED',
    PREPARING = 'PREPARING',
    OUT_FOR_DELIVERY = 'OUT_FOR_DELIVERY',
    DELIVERED = 'DELIVERED',
    CANCELLED = 'CANCELLED'
}

export interface Payment {
    id: number;
    transactionId: string;
    amount: number;
    status: PaymentStatus;
    paymentMethod: string;
    paymentProvider?: string;
    paymentDate?: Date;
}

export enum PaymentStatus {
    PENDING = 'PENDING',
    PROCESSING = 'PROCESSING',
    COMPLETED = 'COMPLETED',
    FAILED = 'FAILED',
    REFUNDED = 'REFUNDED'
}
