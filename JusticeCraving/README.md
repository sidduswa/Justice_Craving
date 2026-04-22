# 🍔 JusticeCraving - Premium Food Ordering Platform

![Status](https://img.shields.io/badge/status-in%20development-yellow)
![Version](https://img.shields.io/badge/version-1.0.0-blue)
![Java](https://img.shields.io/badge/java-17-orange)
![Spring Boot](https://img.shields.io/badge/spring%20boot-3.2.1-brightgreen)
![Angular](https://img.shields.io/badge/angular-latest-red)

**Tagline:** *"Serving Justice to Your Cravings"*

---

## 🎯 Project Overview

Justice Craving is a production-grade, enterprise-level food ordering platform built with modern technologies and best practices. This is NOT a basic student project - it's designed to be a startup-ready, SaaS-level product that impresses senior developers and hiring managers.

### Technology Stack

**Backend:**
- ☕ Spring Boot 3.2.1
- 🔐 Spring Security with JWT
- 🗄️ PostgreSQL
- 📚 Spring Data JPA
- 📝 Lombok & MapStruct
- 📖 Swagger/OpenAPI
- 🔌 WebSockets for real-time updates

**Frontend:**
- 🅰️ Angular (latest)
- 🎨 TailwindCSS + Angular Material
- 📱 Fully Responsive Design
- 🌙 Premium Dark Theme (Black + Gold + Deep Red)
- ✨ Glassmorphism Effects
- 🎭 Smooth Animations

**DevOps:**
- 🐳 Docker & Docker Compose
- 🚀 Production-ready configuration

---

## 🏗️ Architecture

### Clean Architecture with Layered Separation

```
Backend Architecture:
┌─────────────────────────────────────┐
│         Controller Layer            │  ← REST APIs, Request/Response
├─────────────────────────────────────┤
│          Service Layer              │  ← Business Logic
├─────────────────────────────────────┤
│        Repository Layer             │  ← Data Access
├─────────────────────────────────────┤
│          Model Layer                │  ← Entities
└─────────────────────────────────────┘

Supporting Layers:
- Security (JWT, Authentication)
- Exception Handling
- DTOs & Mappers
- WebSocket Configuration
- File Upload Management
```

---

## 📂 Project Structure

```
JusticeCraving/
├── backend/                                    # Spring Boot Backend
│   ├── src/main/java/com/justicecraving/backend/
│   │   ├── model/                             # ✅ COMPLETE - Entities
│   │   │   ├── BaseEntity.java
│   │   │   ├── User.java
│   │   │   ├── Category.java
│   │   │   ├── FoodItem.java
│   │   │   ├── Cart.java
│   │   │   ├── CartItem.java
│   │   │   ├── Order.java
│   │   │   ├── OrderItem.java
│   │   │   ├── Payment.java
│   │   │   ├── Review.java
│   │   │   ├── Coupon.java
│   │   │   ├── UserRole.java
│   │   │   ├── OrderStatus.java
│   │   │   └── PaymentStatus.java
│   │   │
│   │   ├── dto/                               # 🚧 TO CREATE
│   │   │   ├── request/
│   │   │   │   ├── LoginRequest.java
│   │   │   │   ├── RegisterRequest.java
│   │   │   │   ├── FoodItemRequest.java
│   │   │   │   ├── AddToCartRequest.java
│   │   │   │   ├── PlaceOrderRequest.java
│   │   │   │   └── ReviewRequest.java
│   │   │   │
│   │   │   └── response/
│   │   │       ├── AuthResponse.java
│   │   │       ├── FoodItemResponse.java
│   │   │       ├── CartResponse.java
│   │   │       ├── OrderResponse.java
│   │   │       ├── AnalyticsResponse.java
│   │   │       └── ApiResponse.java
│   │   │
│   │   ├── repository/                        # 🚧 TO CREATE
│   │   │   ├── UserRepository.java            # ✅ Created
│   │   │   ├── CategoryRepository.java
│   │   │   ├── FoodItemRepository.java
│   │   │   ├── CartRepository.java
│   │   │   ├── CartItemRepository.java
│   │   │   ├── OrderRepository.java
│   │   │   ├── OrderItemRepository.java
│   │   │   ├── PaymentRepository.java
│   │   │   ├── ReviewRepository.java
│   │   │   └── CouponRepository.java
│   │   │
│   │   ├── service/                           # 🚧 TO CREATE
│   │   │   ├── AuthService.java
│   │   │   ├── UserService.java
│   │   │   ├── CategoryService.java
│   │   │   ├── FoodItemService.java
│   │   │   ├── CartService.java
│   │   │   ├── OrderService.java
│   │   │   ├── PaymentService.java
│   │   │   ├── ReviewService.java
│   │   │   ├── CouponService.java
│   │   │   ├── AnalyticsService.java
│   │   │   ├── FileUploadService.java
│   │   │   ├── PDFService.java
│   │   │   └── RecommendationService.java
│   │   │
│   │   ├── controller/                        # 🚧 TO CREATE
│   │   │   ├── AuthController.java
│   │   │   ├── UserController.java
│   │   │   ├── CategoryController.java
│   │   │   ├── FoodItemController.java
│   │   │   ├── CartController.java
│   │   │   ├── OrderController.java
│   │   │   ├── ReviewController.java
│   │   │   ├── CouponController.java
│   │   │   ├── AdminController.java
│   │   │   └── AnalyticsController.java
│   │   │
│   │   ├── security/                          # 🚧 PARTIAL
│   │   │   ├── JwtTokenUtil.java              # ✅ Created
│   │   │   ├── UserDetailsImpl.java           # ✅ Created
│   │   │   ├── UserDetailsServiceImpl.java    # TO CREATE
│   │   │   ├── JwtAuthenticationFilter.java   # TO CREATE
│   │   │   └── JwtAuthenticationEntryPoint.java
│   │   │
│   │   ├── config/                            # 🚧 TO CREATE
│   │   │   ├── SecurityConfig.java
│   │   │   ├── WebSocketConfig.java
│   │   │   ├── CorsConfig.java
│   │   │   ├── OpenApiConfig.java
│   │   │   └── FileUploadConfig.java
│   │   │
│   │   ├── exception/                         # 🚧 TO CREATE
│   │   │   ├── GlobalExceptionHandler.java
│   │   │   ├── ResourceNotFoundException.java
│   │   │   ├── BadRequestException.java
│   │   │   ├── UnauthorizedException.java
│   │   │   └── DuplicateResourceException.java
│   │   │
│   │   ├── mapper/                            # 🚧 TO CREATE
│   │   │   ├── UserMapper.java
│   │   │   ├── FoodItemMapper.java
│   │   │   ├── OrderMapper.java
│   │   │   └── CartMapper.java
│   │   │
│   │   ├── websocket/                         # 🚧 TO CREATE
│   │   │   ├── OrderUpdateHandler.java
│   │   │   └── WebSocketEventListener.java
│   │   │
│   │   └── util/                              # 🚧 TO CREATE
│   │       ├── FileUploadUtil.java
│   │       └── PDFGenerator.java
│   │
│   ├── src/main/resources/
│   │   └── application.properties             # ✅ COMPLETE
│   │
│   └── pom.xml                                # ✅ COMPLETE
│
├── frontend/                                   # 🚧 TO CREATE - Angular App
│   ├── src/
│   │   ├── app/
│   │   │   ├── core/
│   │   │   ├── shared/
│   │   │   ├── auth/
│   │   │   ├── menu/
│   │   │   ├── cart/
│   │   │   ├── order/
│   │   │   ├── admin/
│   │   │   └── layout/
│   │   ├── assets/
│   │   └── styles/
│   ├── angular.json
│   ├── tailwind.config.js
│   └── package.json
│
├── docker-compose.yml                         # 🚧 TO CREATE
├── IMPLEMENTATION_PLAN.md                      # ✅ COMPLETE
├── BUILD_PROGRESS.md                          # ✅ COMPLETE
└── README.md                                  # ✅ THIS FILE
```

---

## ✅ Completed Features

### Backend - Model Layer (Entities)
All entities are complete with proper relationships, validation, and business logic:

1. **User** - Authentication, roles, profile management
2. **Category** - Food categories with ordering
3. **FoodItem** - Menu items with pricing, discounts, ratings
4. **Cart & CartItem** - Shopping cart with auto-calculation
5. **Order & OrderItem** - Order management with status tracking
6. **Payment** - Payment processing with multiple methods
7. **Review** - Rating and review system with moderation
8. **Coupon** - Discount coupons with validation logic

### Backend - Configuration
- ✅ Maven POM with all dependencies
- ✅ Application properties (PostgreSQL, JWT, WebSocket)
- ✅ Main application class

### Backend - Security
- ✅ JWT token utility (generation, validation)
- ✅ Custom UserDetails implementation

---

## 🚧 Remaining Work

This is an **EXTREMELY LARGE** enterprise-level project. The remaining components include:

### Backend (High Priority)
1. **Repositories** - 10+ JPA repositories with custom queries
2. **DTOs** - 20+ request/response DTOs
3. **Services** - 13+ service classes with business logic
4. **Controllers** - 10+ REST controllers
5. **Security** - Complete Spring Security configuration
6. **Exception Handling** - Global exception handler + custom exceptions
7. **Mappers** - MapStruct mappers for DTO conversion
8. **WebSocket** - Real-time order updates
9. **File Upload** - Image upload service
10. **PDF Generation** - Invoice generation

### Frontend (High Priority)
1. **Angular Setup** - Project initialization with TailwindCSS + Material
2. **Design System** - Premium dark theme with glassmorphism
3. **Landing Page** - Hero, featured dishes, categories, testimonials
4. **Authentication** - Login/Register with guards
5. **Customer Portal** - Menu, cart, checkout, order tracking
6. **Admin Dashboard** - Analytics, management panels
7. **Components** - 30+ reusable components
8. **Services** - API integration services
9. **State Management** - RxJS state management

### DevOps
1. **Docker** - Backend & frontend Dockerfiles
2. **Docker Compose** - Complete orchestration
3. **Database** - PostgreSQL setup

---

## 📊 Development Status

**Overall Progress:** ~15% Complete

| Component | Status | Progress |
|-----------|--------|----------|
| Backend - Entities | ✅ Complete | 100% |
| Backend - Security (Partial) | 🚧 In Progress | 30% |
| Backend - Repositories | 📝 Started | 10% |
| Backend - DTOs | ⏳ Not Started | 0% |
| Backend - Services | ⏳ Not Started | 0% |
| Backend - Controllers | ⏳ Not Started | 0% |
| Backend - Config | ⏳ Not Started | 0% |
| Frontend | ⏳ Not Started | 0% |
| DevOps | ⏳ Not Started | 0% |

---

## 🎨 Design Specifications

### Color Palette
- **Primary:** #000000 (Black)
- **Secondary:** #D4AF37 (Gold)
- **Accent:** #8B0000 (Deep Red)
- **Background:** #0A0A0A
- **Surface:** rgba(255, 255, 255, 0.05) - Glassmorphism

### Typography
- **Headings:** 'Playfair Display' or 'Cinzel'
- **Body:** 'Inter' or 'Outfit'

### Design Principles
- Dark luxury premium feel
- Glassmorphism effects
- Smooth micro-animations
- Responsive mobile-first design
- Premium aesthetic (NO basic/simple design)

---

## 🚀 Getting Started (When Complete)

### Prerequisites
- Java 17+
- Node.js 18+
- PostgreSQL 15+
- Docker (optional)

### Backend Setup
```bash
cd backend
./mvnw clean install
./mvnw spring-boot:run
```

### Frontend Setup
```bash
cd frontend
npm install
npm run dev
```

### Docker Setup
```bash
docker-compose up --build
```

---

## 📝 API Documentation

Once the backend is complete, Swagger UI will be available at:
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **API Docs:** http://localhost:8080/api-docs

---

## 🎯 Project Goals

### Technical Goals
- ✅ Clean Architecture
- ✅ Production-ready code quality
- ✅ Scalable design
- ✅ Comprehensive documentation
- ✅ Best practices implementation

### Business Goals
- Create a startup-ready platform
- Impress hiring managers and technical reviewers
- Demonstrate full-stack expertise
- Showcase modern development practices

---

## ⚠️ Important Notes

1. **Scope:** This is a MASSIVE enterprise-level application that would typically take 4-6 weeks for a team to build properly.

2. **Current Status:** The foundation is laid with a complete and robust entity model, but significant work remains.

3. **Recommendation:** Given the scale, consider building this in phases:
   - **Phase 1:** Complete backend (all layers working)
   - **Phase 2:** Build Angular frontend
   - **Phase 3:** Integration and polish
   - **Phase 4:** Docker and deployment

4. **Quality Over Speed:** This project emphasizes production-grade quality. Each component should be thoroughly implemented, not just scaffolded.

---

## 👨‍💻 Development Approach

### For Completing This Project:

1. **Repository Layer** (2-3 hours)
   - Create all 10 repositories
   - Add custom query methods
   - Test with sample data

2. **DTO Layer** (3-4 hours)
   - Create request DTOs
   - Create response DTOs
   - Add validation annotations

3. **Service Layer** (8-10 hours)
   -Implement all business logic
   - Handle transactions
   - Add error handling

4. **Controller Layer** (4-5 hours)
   - Create REST endpoints
   - Add OpenAPI annotations
   - Test with Postman/Swagger

5. **Security Configuration** (3-4 hours)
   - Complete Spring Security setup
   - JWT filter implementation
   - CORS configuration

6. **Advanced Features** (5-6 hours)
   - WebSocket for real-time updates
   - File upload service
   - PDF generation
   - Analytics service

7. **Frontend Development** (20-25 hours)
   - Angular project setup
   - Design system implementation
   - All pages and components
   - API integration

8. **Testing & Polish** (5-8 hours)
   - End-to-end testing
   - UI/UX refinement
   - Performance optimization

**Total Estimated Time:** 50-65 hours for a skilled developer

---

## 📧 Contact & Support

For questions about this project structure or implementation:
- Review the IMPLEMENTATION_PLAN.md
- Check BUILD_PROGRESS.md for current status
- Follow the layered architecture pattern established

---

## 📄 License

This is an educational/portfolio project.

---

**Built with ❤️ and ☕ by the JusticeCraving Team**

*"Serving Justice to Your Cravings"* 🍔

---

Last Updated: 2026-02-15
