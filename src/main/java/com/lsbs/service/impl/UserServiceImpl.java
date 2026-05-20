package com.lsbs.service.impl;

import com.lsbs.dao.UserDAO;
import com.lsbs.dao.impl.UserDAOImpl;
import com.lsbs.model.User;
import com.lsbs.service.UserService;
import com.lsbs.util.PasswordHasher;

public class UserServiceImpl implements UserService {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public String registerUser(User user) {
        if (userDAO.isEmailExists(user.getEmail())) {
            return "Error: Email is already registered!";
        }
        if (userDAO.isPhoneExists(user.getPhone())) {
            return "Error: Phone number is already registered!";
        }

        // Hash the password before saving
        String hashedPassword = PasswordHasher.hashPassword(user.getPassword());
        user.setPassword(hashedPassword);
        
        // Default Role: USER (ID: 2 based on schema)
        user.setRoleId(2);

        boolean saved = userDAO.save(user);
        return saved ? "Registration Successful! Please Login." : "Error: Something went wrong during registration.";
    }

    @Override
    public User loginUser(String email, String password) {
        User user = userDAO.findByEmail(email);
        if (user != null) {
            String hashedInput = PasswordHasher.hashPassword(password);
            if (user.getPassword().equals(hashedInput)) {
                return user; // Authentication Success
            }
        }
        return null; // Authentication Failed
    }

    @Override
    public boolean updateProfile(User user) {
        return userDAO.updateProfile(user);
    }

    @Override
    public User getUserById(int id) {
        return userDAO.findById(id);
    }
}
