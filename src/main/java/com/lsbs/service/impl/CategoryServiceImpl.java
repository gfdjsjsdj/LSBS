package com.lsbs.service.impl;

import com.lsbs.dao.CategoryDAO;
import com.lsbs.dao.impl.CategoryDAOImpl;
import com.lsbs.model.Category;
import com.lsbs.service.CategoryService;
import java.util.List;

public class CategoryServiceImpl implements CategoryService {

    private CategoryDAO categoryDAO = new CategoryDAOImpl();

    @Override
    public List<Category> getAllCategories() {
        return categoryDAO.findAll();
    }

    @Override
    public Category getCategoryById(int id) {
        return categoryDAO.findById(id);
    }

    @Override
    public boolean addCategory(Category category) {
        if (category.getName() == null || category.getName().trim().isEmpty()) return false;
        return categoryDAO.save(category);
    }

    @Override
    public boolean updateCategory(Category category) {
        if (category.getName() == null || category.getName().trim().isEmpty()) return false;
        return categoryDAO.update(category);
    }

    @Override
    public boolean deleteCategory(int id) {
        return categoryDAO.delete(id);
    }
}
