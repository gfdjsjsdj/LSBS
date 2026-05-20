package com.lsbs.service;

import com.lsbs.model.User;

/**
 * Service interface for User business operations.
 */
public interface UserService {
    String registerUser(User user); // Returns status message
    User loginUser(String email, String password);
    boolean updateProfile(User user);
    User getUserById(int id);
}
