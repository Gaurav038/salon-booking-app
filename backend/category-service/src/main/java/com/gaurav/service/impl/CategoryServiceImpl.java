package com.gaurav.service.impl;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.gaurav.model.Category;
import com.gaurav.repository.CategoryRepository;
import com.gaurav.service.CategoryService;
import com.gaurav.dto.SalonDTO;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public Category saveCategory(Category category, SalonDTO salon) {
        Category newCategory = new Category();
        newCategory.setName(category.getName());
        newCategory.setImage(category.getImage());
        newCategory.setSalonId(salon.getId());

        return categoryRepository.save(newCategory);    
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Set<Category> getAllCategoriesBySalon(Long salonId) {
        return categoryRepository.findBySalonId(salonId);
    }

    @Override
    public Category getCategoryById(Long id) throws Exception {
        return categoryRepository.findById(id)
                .orElseThrow(()->new Exception("category not found"));
    }

    @Override
    public Category updateCategory(Long id, Category category) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateCategory'");
    }

    @Override
    public void deleteCategory(Long id) throws Exception {
        getCategoryById(id);
        categoryRepository.deleteById(id);
    }
}
