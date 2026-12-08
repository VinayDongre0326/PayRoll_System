package service;

import dao.UserDAO;
import model.User;

public class AuthService {

    private UserDAO userDAO;

    public AuthService() {
        userDAO = new UserDAO();
    }

    public User login(String username, String password) {

        // Validate username
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username is required.");
            return null;
        }

        // Validate password
        if (password == null || password.isEmpty()) {
            System.out.println("Password is required.");
            return null;
        }

        // Find user from database
        User user = userDAO.getUserByUsername(username);

        // User not found
        if (user == null) {
            System.out.println("Invalid username or password.");
            return null;
        }

        // Check password
        if (!user.getPassword().equals(password)) {
            System.out.println("Invalid username or password.");
            return null;
        }

        // Login successful
        return user;
    }
}