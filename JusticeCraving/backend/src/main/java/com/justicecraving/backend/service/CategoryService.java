package com.justicecraving.backend.service;

import com.justicecraving.backend.exception.BadRequestException;
import com.justicecraving.backend.exception.ResourceNotFoundException;
import com.justicecraving.backend.model.Category;
import com.justicecraving.backend.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Category Service
 * Manages food categories
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    /**
     * Get all active categories
     */
    public List<Category> getAllActiveCategories() {
        return categoryRepository.findByIsActiveTrueOrderByDisplayOrderAsc();
    }

    /**
     * Get all categories (admin)
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    /**
     * Get category by ID
     */
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));
    }

    /**
     * Create new category (admin)
     */
    @Transactional
    public Category createCategory(String name, String description, String imageUrl, Integer displayOrder) {
        log.info("Creating new category: {}", name);

        if (categoryRepository.existsByName(name)) {
            throw new BadRequestException("Category with this name already exists");
        }

        Category category = Category.builder()
                .name(name)
                .description(description)
                .imageUrl(imageUrl)
                .displayOrder(displayOrder != null ? displayOrder : 0)
                .isActive(true)
                .build();

        return categoryRepository.save(category);
    }

    /**
     * Update category (admin)
     */
    @Transactional
    public Category updateCategory(Long id, String name, String description, String imageUrl,
            Integer displayOrder, Boolean isActive) {
        log.info("Updating category: {}", id);

        Category category = getCategoryById(id);

        if (name != null)
            category.setName(name);
        if (description != null)
            category.setDescription(description);
        if (imageUrl != null)
            category.setImageUrl(imageUrl);
        if (displayOrder != null)
            category.setDisplayOrder(displayOrder);
        if (isActive != null)
            category.setIsActive(isActive);

        return categoryRepository.save(category);
    }

    /**
     * Delete category (admin)
     */
    @Transactional
    public void deleteCategory(Long id) {
        log.info("Deleting category: {}", id);
        Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }
}
