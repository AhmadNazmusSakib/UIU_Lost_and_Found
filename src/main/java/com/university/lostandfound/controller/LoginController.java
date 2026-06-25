package com.university.lostandfound.controller;

import com.university.lostandfound.entity.User;
import com.university.lostandfound.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

/**
 * Login Controller — handles user and admin login, logout, and registration.
 */
@Controller
public class LoginController {

    private final UserRepository userRepository;

    // These values are injected from application.properties
    @Value("${app.admin.username}")
    private String adminUsername;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Autowired
    public LoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // -------------------------------------------------------
    // SHOW LOGIN PAGE
    // GET /login
    // -------------------------------------------------------
    @GetMapping("/login")
    public String showLoginPage(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            @RequestParam(value = "registered", required = false) String registered,
            HttpSession session,
            Model model) {

        // If already logged in as admin, redirect to admin dashboard
        if (Boolean.TRUE.equals(session.getAttribute("isAdmin"))) {
            return "redirect:/admin";
        }
        // If already logged in as user, redirect to user dashboard
        if (Boolean.TRUE.equals(session.getAttribute("isUser"))) {
            return "redirect:/dashboard";
        }

        // Pass messages to the template
        if ("badcredentials".equals(error)) {
            model.addAttribute("errorMsg", "Invalid username or password. Please try again.");
        }
        if ("unauthorized".equals(error)) {
            model.addAttribute("errorMsg", "Please log in to access that page.");
        }
        if (logout != null) {
            model.addAttribute("logoutMsg", "You have been logged out successfully.");
        }
        if (registered != null) {
            model.addAttribute("successMsg", "Registration successful! You can now log in.");
        }

        return "login"; // → templates/login.html
    }

    // -------------------------------------------------------
    // PROCESS LOGIN FORM
    // POST /login
    // -------------------------------------------------------
    @PostMapping("/login")
    public String processLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpSession session) {

        // Check credentials against values in application.properties (Admin)
        if (adminUsername.equals(username) && adminPassword.equals(password)) {
            session.setAttribute("isAdmin", true);
            session.setAttribute("adminName", username);
            session.setMaxInactiveInterval(30 * 60); // session expires after 30 minutes
            return "redirect:/admin"; // go to admin dashboard
        }

        // Check database for regular user
        Optional<User> userOpt = userRepository.findByUsername(username.trim());
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            User user = userOpt.get();
            session.setAttribute("isUser", true);
            session.setAttribute("username", user.getUsername());
            session.setAttribute("name", user.getName());
            session.setMaxInactiveInterval(30 * 60); // session expires after 30 minutes
            return "redirect:/dashboard"; // go to user dashboard
        }

        // Wrong credentials — back to login with error
        return "redirect:/login?error=badcredentials";
    }

    // -------------------------------------------------------
    // SHOW REGISTER PAGE
    // GET /register
    // -------------------------------------------------------
    @GetMapping("/register")
    public String showRegisterPage(HttpSession session, Model model) {
        if (Boolean.TRUE.equals(session.getAttribute("isAdmin"))) {
            return "redirect:/admin";
        }
        if (Boolean.TRUE.equals(session.getAttribute("isUser"))) {
            return "redirect:/dashboard";
        }
        model.addAttribute("user", new User());
        return "register"; // -> templates/register.html
    }

    // -------------------------------------------------------
    // PROCESS REGISTRATION FORM
    // POST /register
    // -------------------------------------------------------
    @PostMapping("/register")
    public String processRegister(
            @ModelAttribute("user") User user,
            Model model,
            HttpSession session) {

        if (user.getUsername() == null || user.getUsername().trim().isEmpty() ||
            user.getPassword() == null || user.getPassword().trim().isEmpty() ||
            user.getName() == null || user.getName().trim().isEmpty()) {
            model.addAttribute("errorMsg", "All fields are required.");
            return "register";
        }

        Optional<User> existing = userRepository.findByUsername(user.getUsername().trim());
        if (existing.isPresent()) {
            model.addAttribute("errorMsg", "Username is already taken.");
            return "register";
        }

        // Save new user
        userRepository.save(user);
        // Auto-login the newly registered user
        session.setAttribute("isUser", true);
        session.setAttribute("username", user.getUsername());
        session.setAttribute("name", user.getName());
        session.setMaxInactiveInterval(30 * 60); // 30 minutes
        return "redirect:/dashboard";
    }

    // -------------------------------------------------------
    // LOGOUT
    // GET /logout
    // -------------------------------------------------------
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // destroy the entire session
        return "redirect:/login?logout";
    }
    // -------------------------------------------------------
    // SHOW ADMIN LOGIN PAGE
    // GET /admin-login
    // -------------------------------------------------------
    @GetMapping("/admin-login")
    public String showAdminLoginPage(HttpSession session, Model model) {
        if (Boolean.TRUE.equals(session.getAttribute("isAdmin"))) {
            return "redirect:/admin";
        }
        if (Boolean.TRUE.equals(session.getAttribute("isUser"))) {
            return "redirect:/dashboard";
        }
        return "admin-login"; // → templates/admin-login.html
    }
}
