package com.lsbs.service.impl;

import com.lsbs.dao.CategoryDAO;
import com.lsbs.dao.ServiceDAO;
import com.lsbs.dao.impl.CategoryDAOImpl;
import com.lsbs.dao.impl.ServiceDAOImpl;
import com.lsbs.model.Category;
import com.lsbs.model.Service;
import com.lsbs.service.ServiceService;
import java.util.List;

public class ServiceServiceImpl implements ServiceService {

    private ServiceDAO serviceDAO = new ServiceDAOImpl();
    private CategoryDAO categoryDAO = new CategoryDAOImpl();

    @Override
    public boolean addService(Service service) {
        // Business Logic: Ensure price is valid
        if (service.getPrice().doubleValue() < 0) return false;
        return serviceDAO.save(service);
    }

    @Override
    public boolean updateService(Service service) {
        if (service.getPrice().doubleValue() < 0) return false;
        return serviceDAO.update(service);
    }

    @Override
    public boolean deleteService(int id) {
        return serviceDAO.delete(id);
    }

    @Override
    public Service getServiceById(int id) {
        return serviceDAO.findById(id);
    }

    @Override
    public List<Service> getAllServices() {
        return serviceDAO.findAll();
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryDAO.findAll();
    }

    @Override
    public List<Service> getServicesByCategory(int categoryId) {
        return serviceDAO.findByCategory(categoryId);
    }

    @Override
    public List<Service> searchServices(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return serviceDAO.findAll();
        }
        return serviceDAO.searchByName(keyword.trim());
    }
}
