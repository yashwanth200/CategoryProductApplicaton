package com.apllication.CategoryProduct.service;

import com.apllication.CategoryProduct.entity.Category;
import com.apllication.CategoryProduct.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public Category create(Category category){
        return categoryRepository.save(category);
    }

    public List<Category> findAll(){
        return categoryRepository.findAll();
    }

    public Category updateById(Long id, Category category){
        Category existingCategory = categoryRepository
                .findById(id)
                .orElseThrow(()-> new RuntimeException("Category not found with id:"+ id));
        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());
        return categoryRepository.save(existingCategory);
    }
    public void deleteById(Long id){
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Category not found with id:"+ id));
        categoryRepository.deleteById(id);
    }

}
