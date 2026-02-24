package com.apllication.CategoryProduct.repository;

import com.apllication.CategoryProduct.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends
        JpaRepository<Category,Long> {
}
