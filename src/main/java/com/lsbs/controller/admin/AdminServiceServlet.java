package com.lsbs.controller.admin;

import com.lsbs.model.Service;
import com.lsbs.service.ServiceService;
import com.lsbs.service.impl.ServiceServiceImpl;
import com.lsbs.util.FileUploadUtil;
import com.lsbs.util.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/admin/services")
@MultipartConfig(
    maxFileSize = 5242880,      // 5MB
    maxRequestSize = 10485760    // 10MB
)
public class AdminServiceServlet extends HttpServlet {

    private ServiceService serviceService = new ServiceServiceImpl();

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
                deleteService(request, response);
                break;
            default:
                listServices(request, response);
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
                Logger.info("Calling updateService()");
                updateService(request, response);
            } else {
                Logger.info("Calling insertService()");
                insertService(request, response);
            }
        } catch (Throwable t) {
            Logger.error("CRITICAL: Exception in AdminServiceServlet.doPost", t);
            t.printStackTrace();
            try {
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=" 
                    + java.net.URLEncoder.encode(t.getClass().getSimpleName() + ": " + t.getMessage(), "UTF-8"));
            } catch (IOException ioEx) {
                Logger.error("Failed to send error redirect in doPost catch: " + ioEx.getMessage());
            }
        }
    }

    private void listServices(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<Service> services = serviceService.getAllServices();
            request.setAttribute("services", services);
            request.setAttribute("pageTitle", "Manage Services");
            request.getRequestDispatcher("/WEB-INF/views/admin/listServices.jsp").forward(request, response);
        } catch (Exception e) {
            Logger.error("Error in listServices: " + e.getMessage(), e);
            response.sendError(500, "Error listing services");
        }
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            request.setAttribute("categories", serviceService.getAllCategories());
            request.setAttribute("pageTitle", "Add New Service");
            request.getRequestDispatcher("/WEB-INF/views/admin/serviceForm.jsp").forward(request, response);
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
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list");
                return;
            }
            
            int id = Integer.parseInt(idStr);
            Service service = serviceService.getServiceById(id);
            
            if (service == null) {
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Service+not+found");
                return;
            }
            
            request.setAttribute("service", service);
            request.setAttribute("categories", serviceService.getAllCategories());
            request.setAttribute("pageTitle", "Edit Service");
            request.getRequestDispatcher("/WEB-INF/views/admin/serviceForm.jsp").forward(request, response);
        } catch (Exception e) {
            Logger.error("Error in showEditForm: " + e.getMessage(), e);
            response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Error+loading+form");
        }
    }

    private void insertService(HttpServletRequest request, HttpServletResponse response) {
        Logger.info(">>> INSERTING SERVICE START <<<");
        try {
            Logger.info("Step 1: Mapping request to service object");
            Service service = mapRequestToService(request, null);
            
            if (service == null) {
                Logger.error("✗ Service object is null - validation failed");
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Validation+failed");
                return;
            }
            
            Logger.info("Step 2: Service object created successfully");
            Logger.info("  Name: " + service.getName());
            Logger.info("  Price: " + service.getPrice());
            Logger.info("  Category ID: " + service.getCategoryId());
            Logger.info("  Image Path: " + service.getImagePath());
            
            Logger.info("Step 3: Adding service to database");
            boolean added = serviceService.addService(service);
            
            if (!added) {
                Logger.error("✗ Database returned false for addService()");
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Database+error");
                return;
            }
            
            Logger.info("✓ Service added successfully!");
            Logger.info(">>> INSERTING SERVICE END <<<");
            response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=added");
            
        } catch (IOException e) {
            Logger.error("✗ IOException in insertService: " + e.getMessage(), e);
        } catch (Exception e) {
            Logger.error("✗ Exception in insertService: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            e.printStackTrace();
            try {
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Processing+failed");
            } catch (IOException ioEx) {
                Logger.error("Failed to send error redirect: " + ioEx.getMessage());
            }
        }
    }

    private void updateService(HttpServletRequest request, HttpServletResponse response) {
        Logger.info(">>> UPDATING SERVICE START <<<");
        try {
            String idStr = request.getParameter("id");
            if (idStr == null || idStr.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=No+ID+provided");
                return;
            }
            
            int serviceId = Integer.parseInt(idStr);
            Service existingService = serviceService.getServiceById(serviceId);
            
            if (existingService == null) {
                Logger.error("✗ Service not found with ID: " + serviceId);
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Service+not+found");
                return;
            }
            
            Logger.info("Step 1: Mapping request to service object");
            Service service = mapRequestToService(request, existingService);
            
            if (service == null) {
                Logger.error("✗ Service object is null - validation failed");
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Validation+failed");
                return;
            }
            
            service.setId(serviceId);
            Logger.info("Step 2: Updating service in database");
            
            boolean updated = serviceService.updateService(service);
            
            if (!updated) {
                Logger.error("✗ Database returned false for updateService()");
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Database+error");
                return;
            }
            
            Logger.info("✓ Service updated successfully!");
            Logger.info(">>> UPDATING SERVICE END <<<");
            response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=updated");
            
        } catch (IOException e) {
            Logger.error("✗ IOException in updateService: " + e.getMessage(), e);
        } catch (Exception e) {
            Logger.error("✗ Exception in updateService: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            e.printStackTrace();
            try {
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Processing+failed");
            } catch (IOException ioEx) {
                Logger.error("Failed to send error redirect: " + ioEx.getMessage());
            }
        }
    }

    private void deleteService(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        try {
            String idStr = request.getParameter("id");
            if (idStr == null || idStr.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list");
                return;
            }
            
            int id = Integer.parseInt(idStr);
            boolean deleted = serviceService.deleteService(id);
            
            if (deleted) {
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=deleted");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Failed+to+delete");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Invalid+service+ID");
        } catch (Exception e) {
            Logger.error("Error deleting service: " + e.getMessage(), e);
            response.sendRedirect(request.getContextPath() + "/admin/services?action=list&msg=error&detail=Server+error");
        }
    }

    private Service mapRequestToService(HttpServletRequest request, Service existingService) {
        Logger.info("  mapRequestToService: Starting");
        
        try {
            // Extract parameters
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            String categoryIdStr = request.getParameter("categoryId");
            
            Logger.info("  Extracted params - name: " + name + ", price: " + priceStr + ", categoryId: " + categoryIdStr);
            
            // Validate required fields
            if (name == null || name.trim().isEmpty()) {
                Logger.error("  ✗ Service name is empty");
                return null;
            }
            
            if (priceStr == null || priceStr.trim().isEmpty()) {
                Logger.error("  ✗ Price is empty");
                return null;
            }
            
            if (categoryIdStr == null || categoryIdStr.trim().isEmpty()) {
                Logger.error("  ✗ Category ID is empty");
                return null;
            }
            
            // Parse numeric fields
            BigDecimal price = null;
            Integer categoryId = null;
            
            try {
                price = new BigDecimal(priceStr);
                if (price.compareTo(BigDecimal.ZERO) < 0) {
                    Logger.error("  ✗ Price cannot be negative");
                    return null;
                }
            } catch (NumberFormatException e) {
                Logger.error("  ✗ Invalid price format: " + priceStr);
                return null;
            }
            
            try {
                categoryId = Integer.parseInt(categoryIdStr);
            } catch (NumberFormatException e) {
                Logger.error("  ✗ Invalid category ID format: " + categoryIdStr);
                return null;
            }
            
            // Create service object
            Service service = new Service();
            service.setName(name.trim());
            service.setDescription(description != null ? description.trim() : "");
            service.setPrice(price);
            service.setCategoryId(categoryId);
            
            Logger.info("  ✓ All parameters validated and set");
            
            // Handle image upload
            Logger.info("  Starting image upload processing");
            try {
                String uploadedImagePath = FileUploadUtil.uploadImage(request, "image", "assets/img/services");
                
                if (uploadedImagePath != null) {
                    Logger.info("  ✓ New image uploaded: " + uploadedImagePath);
                    service.setImagePath(uploadedImagePath);
                } else if (existingService != null && existingService.getImagePath() != null) {
                    Logger.info("  No new image provided, preserving existing image");
                    service.setImagePath(existingService.getImagePath());
                } else {
                    Logger.info("  No image for this service");
                    service.setImagePath(null);
                }
            } catch (Exception e) {
                Logger.error("  ⚠ Error during image upload (continuing without image): " + e.getMessage());
                if (existingService != null && existingService.getImagePath() != null) {
                    service.setImagePath(existingService.getImagePath());
                }
            }
            
            Logger.info("  ✓ mapRequestToService complete");
            return service;
            
        } catch (Exception e) {
            Logger.error("  ✗ Exception in mapRequestToService: " + e.getMessage(), e);
            return null;
        }
    }
}
