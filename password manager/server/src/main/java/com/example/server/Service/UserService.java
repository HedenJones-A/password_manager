package com.example.server.Service;

import com.example.server.Model.User;
import com.example.server.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final PasswordService passwordService;

    public UserService(UserRepository userRepo, PasswordService passwordService) {
        this.userRepo = userRepo;
        this.passwordService = passwordService;
    }

    // Register new user
    public User register(User user) {
        user.setPassword(passwordService.hash(user.getPassword()));
        return userRepo.save(user);
    }

    // Authenticate user (return role if valid, null if invalid)
    public String authenticate(String username, String password) {
        Optional<User> userOpt = userRepo.findByUsername(username);
        if (userOpt.isPresent()) {
            User u = userOpt.get();
            if (passwordService.matches(password, u.getPassword())) {
                return u.getRole().name();
            }
        }
        return null;
    }

    // List all users (admin only)
    public List<User> allUsers() {
        return userRepo.findAll();
    }

    // Delete a user
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
}
