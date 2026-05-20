package com.lsbs.dao;

import com.lsbs.model.Service;
import java.util.List;

public interface ServiceDAO {
    boolean save(Service service);
    boolean update(Service service);
    boolean delete(int id);
    Service findById(int id);
    List<Service> findAll();
    List<Service> findByCategory(int categoryId);
    List<Service> searchByName(String keyword);
}
