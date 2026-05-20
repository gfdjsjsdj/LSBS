package com.lsbs.service;

import com.lsbs.model.Category;
import com.lsbs.model.Service;
import java.util.List;

public interface ServiceService {
    boolean addService(Service service);
    boolean updateService(Service service);
    boolean deleteService(int id);
    Service getServiceById(int id);
    List<Service> getAllServices();
    List<Category> getAllCategories();
    List<Service> getServicesByCategory(int categoryId);
    List<Service> searchServices(String keyword);
}
