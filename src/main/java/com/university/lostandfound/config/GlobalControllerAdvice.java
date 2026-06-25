package com.university.lostandfound.config;

import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Exposes frequently used session attributes to all Thymeleaf templates.
 * This avoids Thymeleaf trying to call getters on the raw HttpSession object.
 */
@ControllerAdvice
public class GlobalControllerAdvice {

    @ModelAttribute
    public void addSessionAttributes(Model model, HttpSession session) {
        // Directly expose the HttpSession (optional, can be used in templates)
        // Create a map to expose session attributes for Thymeleaf templates
        java.util.Map<String, Object> sessionMap = new java.util.HashMap<>();
        sessionMap.put("isUser", session.getAttribute("isUser"));
        sessionMap.put("isAdmin", session.getAttribute("isAdmin"));
        sessionMap.put("username", session.getAttribute("username"));
        sessionMap.put("displayName", session.getAttribute("name")); // user name
        sessionMap.put("adminName", session.getAttribute("adminName"));
        model.addAttribute("session", sessionMap);
        // Also expose individual attributes for convenience
        model.addAttribute("isUser", sessionMap.get("isUser"));
        model.addAttribute("isAdmin", sessionMap.get("isAdmin"));
        model.addAttribute("username", sessionMap.get("username"));
        model.addAttribute("displayName", sessionMap.get("displayName"));
        model.addAttribute("adminName", sessionMap.get("adminName"));
    }
}
