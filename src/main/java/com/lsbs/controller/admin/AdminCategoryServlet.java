package com.lsbs.controller.admin;

import com.lsbs.model.Category;
import com.lsbs.service.CategoryService;
import com.lsbs.service.impl.CategoryServiceImpl;
import com.lsbs.util.FileUploadUtil;
import com.lsbs.util.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/categories")
@MultipartConfig(
    maxFileSize = 5242880,      // 5MB
    maxRequestSize = 10485760    // 10MB
)
public class AdminCategoryServlet extends HttpServlet {

    private CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                showNewForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteCategory(request, response);
                break;
            default:
                listCategories(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            Logger.info("=== doPost CALLED ===");
            
            // Check if request is multipart
            String contentType = request.getContentType();
            Logger.info("Content-Type: " + contentType);
            
            String action = request.getParameter("action");
            Logger.info("Action parameter: " + action);
            
            if ("update".equals(action)) {
                Logger.info("Calling updateCategory()");
                updateCategory(request, response);
            } else {
                Logger.info("Calling insertCategory()");
                insertCategory(request, response);
            }
        } catch (Throwable t) {
            Logger.error("CRITICAL: Exception in AdminCategoryServlet.doPost", t);
            t.printStackTrace();
            try {
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=" 
                    + java.net.URLEncoder.encode(t.getClass().getSimpleName() + ": " + t.getMessage(), "UTF-8"));
            } catch (IOException ioEx) {
                Logger.error("Failed to send error redirect in doPost catch: " + ioEx.getMessage());
            }
        }
    }

    private void listCategories(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<Category> categories = categoryService.getAllCategories();
            request.setAttribute("categories", categories);
            request.setAttribute("pageTitle", "Manage Categories");
            request.getRequestDispatcher("/WEB-INF/views/admin/listCategories.jsp").forward(request, response);
        } catch (Exception e) {
            Logger.error("Error in listCategories: " + e.getMessage(), e);
            response.sendError(500, "Error listing categories");
        }
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            request.setAttribute("pageTitle", "Add New Category");
            request.getRequestDispatcher("/WEB-INF/views/admin/categoryForm.jsp").forward(request, response);
        } catch (Exception e) {
            Logger.error("Error in showNewForm: " + e.getMessage(), e);
            response.sendError(500, "Error showing form");
        }
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            String idStr = request.getParameter("id");
            if (idStr == null || idStr.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list");
                return;
            }
            
            int id = Integer.parseInt(idStr);
            Category category = categoryService.getCategoryById(id);
            
            if (category == null) {
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Category+not+found");
                return;
            }
            
            request.setAttribute("category", category);
            request.setAttribute("pageTitle", "Edit Category");
            request.getRequestDispatcher("/WEB-INF/views/admin/categoryForm.jsp").forward(request, response);
        } catch (Exception e) {
            Logger.error("Error in showEditForm: " + e.getMessage(), e);
            response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Error+loading+form");
        }
    }

    private void insertCategory(HttpServletRequest request, HttpServletResponse response) {
        Logger.info(">>> INSERTING CATEGORY START <<<");
        try {
            Logger.info("Step 1: Mapping request to category object");
            Category category = mapRequestToCategory(request, null);
            
            if (category == null) {
                Logger.error("✗ Category object is null - validation failed");
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Validation+failed");
                return;
            }
            
            Logger.info("Step 2: Category object created successfully");
            Logger.info("  Name: " + category.getName());
            Logger.info("  Description: " + category.getDescription());
            Logger.info("  Image Path: " + category.getImagePath());
            
            Logger.info("Step 3: Adding category to database");
            boolean added = categoryService.addCategory(category);
            
            if (!added) {
                Logger.error("✗ Database returned false for addCategory()");
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Database+error");
                return;
            }
            
            Logger.info("✓ Category added successfully!");
            Logger.info(">>> INSERTING CATEGORY END <<<");
            response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=added");
            
        } catch (IOException e) {
            Logger.error("✗ IOException in insertCategory: " + e.getMessage(), e);
        } catch (Exception e) {
            Logger.error("✗ Exception in insertCategory: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            e.printStackTrace();
            try {
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Processing+failed");
            } catch (IOException ioEx) {
                Logger.error("Failed to send error redirect: " + ioEx.getMessage());
            }
        }
    }

    private void updateCategory(HttpServletRequest request, HttpServletResponse response) {
        Logger.info(">>> UPDATING CATEGORY START <<<");
        try {
            String idStr = request.getParameter("id");
            if (idStr == null || idStr.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=No+ID+provided");
                return;
            }
            
            int categoryId = Integer.parseInt(idStr);
            Category existingCategory = categoryService.getCategoryById(categoryId);
            
            if (existingCategory == null) {
                Logger.error("✗ Category not found with ID: " + categoryId);
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Category+not+found");
                return;
            }
            
            Logger.info("Step 1: Mapping request to category object");
            Category category = mapRequestToCategory(request, existingCategory);
            
            if (category == null) {
                Logger.error("✗ Category object is null - validation failed");
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Validation+failed");
                return;
            }
            
            category.setId(categoryId);
            Logger.info("Step 2: Updating category in database");
            
            boolean updated = categoryService.updateCategory(category);
            
            if (!updated) {
                Logger.error("✗ Database returned false for updateCategory()");
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Database+error");
                return;
            }
            
            Logger.info("✓ Category updated successfully!");
            Logger.info(">>> UPDATING CATEGORY END <<<");
            response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=updated");
            
        } catch (IOException e) {
            Logger.error("✗ IOException in updateCategory: " + e.getMessage(), e);
        } catch (Exception e) {
            Logger.error("✗ Exception in updateCategory: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            e.printStackTrace();
            try {
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Processing+failed");
            } catch (IOException ioEx) {
                Logger.error("Failed to send error redirect: " + ioEx.getMessage());
            }
        }
    }

    private void deleteCategory(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        try {
            String idStr = request.getParameter("id");
            if (idStr == null || idStr.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list");
                return;
            }
            
            int id = Integer.parseInt(idStr);
            boolean deleted = categoryService.deleteCategory(id);
            
            if (deleted) {
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=deleted");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Failed+to+delete");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Invalid+category+ID");
        } catch (Exception e) {
            Logger.error("Error deleting category: " + e.getMessage(), e);
            response.sendRedirect(request.getContextPath() + "/admin/categories?action=list&msg=error&detail=Server+error");
        }
    }

    private Category mapRequestToCategory(HttpServletRequest request, Category existingCategory) {
        Logger.info("  mapRequestToCategory: Starting");
        
        try {
            // Extract parameters
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            
            Logger.info("  Extracted params - name: " + name);
            
            // Validate required fields
            if (name == null || name.trim().isEmpty()) {
                Logger.error("  ✗ Category name is empty");
                return null;
            }
            
            // Create category object
            Category category = new Category();
            category.setName(name.trim());
            category.setDescription(description != null ? description.trim() : "");
            
            Logger.info("  ✓ All parameters validated and set");
            
            // Handle image upload
            Logger.info("  Starting image upload processing");
            try {
                String uploadedImagePath = FileUploadUtil.uploadImage(request, "image", "assets/img/categories");
                
                if (uploadedImagePath != null) {
                    Logger.info("  ✓ New image uploaded: " + uploadedImagePath);
                    category.setImagePath(uploadedImagePath);
                } else if (existingCategory != null && existingCategory.getImagePath() != null) {
                    Logger.info("  No new image provided, preserving existing image");
                    category.setImagePath(existingCategory.getImagePath());
                } else {
                    Logger.info("  No image for this category");
                    category.setImagePath(null);
                }
            } catch (Exception e) {
                Logger.error("  ⚠ Error during image upload (continuing without image): " + e.getMessage());
                if (existingCategory != null && existingCategory.getImagePath() != null) {
                    category.setImagePath(existingCategory.getImagePath());
                }
            }
            
            Logger.info("  ✓ mapRequestToCategory complete");
            return category;
            
        } catch (Exception e) {
            Logger.error("  ✗ Exception in mapRequestToCategory: " + e.getMessage(), e);
            return null;
        }
    }
}
