package com.university.lostandfound.controller;

import com.university.lostandfound.service.ItemService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * UserDashboardController — handles the logged-in user dashboard view.
 */
@Controller
public class UserDashboardController {

    private final ItemService itemService;

    @Autowired
    public UserDashboardController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/dashboard")
    public String showUserDashboard(
            @RequestParam(value = "filter", required = false) String filter,
            HttpSession session,
            Model model) {

        // Retrieve current logged in user from session
        String username = (String) session.getAttribute("username");
        String name = (String) session.getAttribute("name");

        if (username == null) {
            return "redirect:/login?error=unauthorized";
        }

        // Fetch user's reported items
        model.addAttribute("items", itemService.getUserItems(username, filter));
        model.addAttribute("currentFilter", filter != null ? filter : "");

        // Stats for this specific user
        model.addAttribute("totalCount", itemService.countUserItems(username));
        model.addAttribute("lostCount", itemService.countUserItemsByStatus(username, "LOST"));
        model.addAttribute("foundCount", itemService.countUserItemsByStatus(username, "FOUND"));
        model.addAttribute("displayName", name);

        return "dashboard"; // -> templates/dashboard.html
    }
}
