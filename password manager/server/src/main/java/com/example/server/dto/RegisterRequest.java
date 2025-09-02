package com.example.server.dto;

import com.example.server.Model.Role;

public class RegisterRequest {
    private String username;
    private String password;
    private Role role; // USER or ADMIN

    // --- Getters & Setters ---
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}
