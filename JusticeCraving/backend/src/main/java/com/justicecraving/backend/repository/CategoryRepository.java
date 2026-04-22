package com.justicecraving.backend.repository;

import com.justicecraving.backend.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByIsActiveTrue();

    List<Category> findByIsActiveTrueOrderByDisplayOrderAsc();

    boolean existsByName(String name);
}
