package com.justicecraving.backend.bootstrap;

import com.justicecraving.backend.model.Category;
import com.justicecraving.backend.model.FoodItem;
import com.justicecraving.backend.model.User;
import com.justicecraving.backend.model.UserRole;
import com.justicecraving.backend.repository.CategoryRepository;
import com.justicecraving.backend.repository.FoodItemRepository;
import com.justicecraving.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

        private final CategoryRepository categoryRepository;
        private final FoodItemRepository foodItemRepository;
        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;

        @Override
        public void run(String... args) throws Exception {
                if (categoryRepository.count() == 0) {
                        seedCategories();
                }
        }

        private void seedCategories() {
                log.info("Seeding initial data...");

                // Create Categories
                Category burgers = Category.builder().name("Burgers").description("Juicy and delicious burgers")
                                .build();
                Category pizzas = Category.builder().name("Pizzas").description("Authentic Italian pizzas").build();
                Category sides = Category.builder().name("Sides").description("Perfect companions for your meal")
                                .build();
                Category drinks = Category.builder().name("Drinks").description("Refreshing beverages").build();
                Category desserts = Category.builder().name("Desserts").description("Sweet treats").build();

                categoryRepository.saveAll(Arrays.asList(burgers, pizzas, sides, drinks, desserts));

                // seed Food Items
                seedFoodItems(burgers, pizzas, sides, drinks, desserts);

                // Seed Users
                seedUsers();

                log.info("Data seeding completed!");
        }

        private void seedFoodItems(Category burgers, Category pizzas, Category sides, Category drinks,
                        Category desserts) {

                // Burgers
                FoodItem classicBurger = FoodItem.builder()
                                .name("Classic Cheeseburger")
                                .description("Beef patty with cheddar cheese, lettuce, tomato, and secret sauce.")
                                .price(new BigDecimal("12.99"))
                                .imageUrl(
                                                "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80")
                                .isVegetarian(false)
                                .isVegan(false)
                                .isAvailable(true)
                                .isFeatured(true)
                                .category(burgers)
                                .build();

                FoodItem veggieBurger = FoodItem.builder()
                                .name("Ultimate Veggie Burger")
                                .description("Plant-based patty with avocado, sprouts, and vegan mayo.")
                                .price(new BigDecimal("14.50"))
                                .imageUrl(
                                                "https://images.unsplash.com/photo-1520072959219-c595dc870360?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80")
                                .isVegetarian(true)
                                .isVegan(true)
                                .isAvailable(true)
                                .isFeatured(true)
                                .category(burgers)
                                .build();

                // Pizzas
                FoodItem margheritaPizza = FoodItem.builder()
                                .name("Margherita Pizza")
                                .description("Classic tomato sauce, fresh mozzarella, and basil.")
                                .price(new BigDecimal("16.00"))
                                .imageUrl(
                                                "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80")
                                .isVegetarian(true)
                                .isVegan(false)
                                .isAvailable(true)
                                .isFeatured(true)
                                .category(pizzas)
                                .build();

                FoodItem pepperoniPizza = FoodItem.builder()
                                .name("Pepperoni Feast")
                                .description("Loaded with pepperoni and extra cheese.")
                                .price(new BigDecimal("18.50"))
                                .imageUrl(
                                                "https://images.unsplash.com/photo-1628840042765-356cda07504e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80")
                                .isVegetarian(false)
                                .isVegan(false)
                                .isAvailable(true)
                                .isFeatured(true)
                                .category(pizzas)
                                .build();

                // Sides
                FoodItem fries = FoodItem.builder()
                                .name("Golden Fries")
                                .description("Crispy, golden, and perfectly salted.")
                                .price(new BigDecimal("4.50"))
                                .imageUrl(
                                                "https://images.unsplash.com/photo-1630384060421-cb20d0e0649d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80")
                                .isVegetarian(true)
                                .isVegan(true)
                                .isAvailable(true)
                                .isFeatured(true)
                                .category(sides)
                                .build();

                // Drinks
                FoodItem cola = FoodItem.builder()
                                .name("Classic Cola")
                                .description("Ice-cold refreshing cola.")
                                .price(new BigDecimal("2.50"))
                                .imageUrl(
                                                "https://images.unsplash.com/photo-1622483767028-3f66f32aef97?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80")
                                .isVegetarian(true)
                                .isVegan(true)
                                .isAvailable(true)
                                .isFeatured(false)
                                .category(drinks)
                                .build();

                // Desserts
                FoodItem cheesecake = FoodItem.builder()
                                .name("New York Cheesecake")
                                .description("Creamy cheesecake with a graham cracker crust.")
                                .price(new BigDecimal("7.00"))
                                .imageUrl(
                                                "https://images.unsplash.com/photo-1524351199678-941a58a3df50?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80")
                                .isVegetarian(true)
                                .isVegan(false)
                                .isAvailable(true)
                                .isFeatured(true)
                                .category(desserts)
                                .build();

                foodItemRepository.saveAll(
                                Arrays.asList(classicBurger, veggieBurger, margheritaPizza, pepperoniPizza, fries, cola,
                                                cheesecake));
        }

        private void seedUsers() {
                if (userRepository.findByUsername("admin").isEmpty()) {
                        User admin = User.builder()
                                        .username("admin")
                                        .password(passwordEncoder.encode("admin123"))
                                        .email("admin@justicecraving.com")
                                        .fullName("Admin User")
                                        .role(UserRole.ADMIN)
                                        .isActive(true)
                                        .build();
                        userRepository.save(admin);
                        log.info("Admin user created: username=admin, password=admin123");
                }

                if (userRepository.findByUsername("user").isEmpty()) {
                        User user = User.builder()
                                        .username("user")
                                        .password(passwordEncoder.encode("user123"))
                                        .email("user@example.com")
                                        .fullName("Regular User")
                                        .role(UserRole.USER)
                                        .isActive(true)
                                        .build();
                        userRepository.save(user);
                        log.info("Regular user created: username=user, password=user123");
                }
        }
}
