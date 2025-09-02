package com.example.server.Model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password; // store BCrypt hash

    @Enumerated(EnumType.STRING)
    private Role role = Role.USER; // default role is USER

    // One user can have many vault items
    

@OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
@JsonIgnore   // Prevents infinite recursion
private List<VaultItem> items = new ArrayList<>();


    // --- Getters & Setters ---
    public Long getId() { return id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public List<VaultItem> getItems() { return items; }
    public void setItems(List<VaultItem> items) { this.items = items; }
}
