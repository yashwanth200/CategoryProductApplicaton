package com.apllication.CategoryProduct.controller;

import com.apllication.CategoryProduct.entity.Category;
import com.apllication.CategoryProduct.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public Category createCategory(@RequestBody Category category){
        return categoryService.create(category);
    }

    @GetMapping
    public List<Category> findAll(){
        return categoryService.findAll();
    }

    @PutMapping("/{id}")
    public Category updateById(@PathVariable Long id,@RequestBody Category category){
        return categoryService.updateById(id,category);
    }
    @DeleteMapping("{id}")
     public  void deleteById(@PathVariable Long id){
         categoryService.deleteById(id);
     }
}
