package com.university.lostandfound.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * =============================================
 * User Entity (Database Table: APP_USER)
 * =============================================
 */
@Entity
@Table(name = "app_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Username is required")
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @NotBlank(message = "Password is required")
    @Column(nullable = false, length = 100)
    private String password;

    @NotBlank(message = "Name is required")
    @Column(nullable = false, length = 100)
    private String name;

    // Role field (USER by default)
    @Column(nullable = false, length = 20)
    private String role = "USER";

    // Default Constructor (required by JPA)
    public User() {}

    // Full Constructor
    public User(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.role = "USER";
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

}
