package com.devtiro.blog.services.impl;

import com.devtiro.blog.domain.entities.Category;
import com.devtiro.blog.repositories.CategoryRepository;
import com.devtiro.blog.services.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service // its object will be directly made available or injected to be used by the controller
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository; // the constructor will automatically be created for all "final" methods or variables as it is declared as @RequiredArgsConstructor

    @Override
    public List<Category> listCategories() {
        return categoryRepository.findAllWithPostCount(); // we could have used findAll() default method, but, since we have delcared "postCount" variable in DTO of category we now have to use custom query as mentions in Category Repository . 
        // thats why we have used the category repo object . 
    }

    @Override
    @Transactional // we are making multiple database calls for this method and all should happen in single transaction . 
    public Category createCategory(Category category) {
        String categoryName = category.getName();

        // we have implemented "existsByNameIgnoreCase" vaiable in category repository.
        if(categoryRepository.existsByNameIgnoreCase(categoryName)) {
            throw new IllegalArgumentException("Category already exists with name: " + categoryName);
        }
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(UUID id) {
        Optional<Category> category = categoryRepository.findById(id);
        if(category.isPresent()) {
            if(!category.get().getPosts().isEmpty()) {
                throw new IllegalStateException("Category has posts associated with it");
            }
            categoryRepository.deleteById(id);
        }
    }

    @Override
    public Category getCategoryById(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found with id" + id));
    }

}
