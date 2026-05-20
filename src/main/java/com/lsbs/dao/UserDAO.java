package com.lsbs.dao;

import com.lsbs.model.User;
import java.util.List;

/**
 * Interface for User Data Access Object.
 */
public interface UserDAO {
    boolean save(User user);
    User findByEmail(String email);
    boolean isEmailExists(String email);
    boolean isPhoneExists(String phone);
    User findById(int id);
    List<User> findAll();
    boolean updateProfile(User user);
    boolean delete(int id);
}
