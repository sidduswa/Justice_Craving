import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
    {
        path: '',
        loadComponent: () => import('./pages/home.component').then(m => m.HomeComponent)
    },
    {
        path: 'menu',
        loadComponent: () => import('./pages/menu.component').then(m => m.MenuComponent)
    },
    {
        path: 'login',
        loadComponent: () => import('./pages/login.component').then(m => m.LoginComponent)
    },
    {
        path: 'register',
        loadComponent: () => import('./pages/register.component').then(m => m.RegisterComponent)
    },
    {
        path: 'cart',
        loadComponent: () => import('./pages/cart.component').then(m => m.CartComponent),
        canActivate: [authGuard]
    },
    {
        path: 'checkout',
        loadComponent: () => import('./pages/checkout.component').then(m => m.CheckoutComponent),
        canActivate: [authGuard]
    },
    {
        path: 'orders',
        loadComponent: () => import('./pages/orders.component').then(m => m.OrdersComponent),
        canActivate: [authGuard]
    },
    {
        path: 'profile',
        loadComponent: () => import('./pages/profile.component').then(m => m.ProfileComponent),
        canActivate: [authGuard]
    },
    {
        path: '**',
        redirectTo: ''
    }
];
