import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, RouterLinkActive } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { CartService } from '../../services/cart.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [CommonModule, RouterLink, RouterLinkActive],
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.scss']
})
export class NavbarComponent implements OnInit {
  private authService = inject(AuthService);
  private cartService = inject(CartService);

  isAuthenticated$ = this.authService.isAuthenticated$;
  currentUser$ = this.authService.currentUser$;
  cart$ = this.cartService.cart$;
  
  showProfileMenu = signal(false);

  ngOnInit() {
    // Load cart if authenticated
    if (this.authService.isAuthenticated()) {
      this.cartService.getCart().subscribe();
    }
  }

  toggleProfileMenu() {
    this.showProfileMenu.set(!this.showProfileMenu());
  }

  closeProfileMenu() {
    this.showProfileMenu.set(false);
  }

  logout() {
    this.authService.logout();
    this.closeProfileMenu();
  }
}
