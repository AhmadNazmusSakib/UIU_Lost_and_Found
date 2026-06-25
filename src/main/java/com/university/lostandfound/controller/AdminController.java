package com.university.lostandfound.controller;

import com.university.lostandfound.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Admin Controller — admin-only routes.
 *
 * ALL routes here are protected by AuthInterceptor
 * (registered in WebConfig for /admin/** and /delete/**)
 *
 * Routes:
 *   GET  /admin            → admin dashboard (all items + pending)
 *   POST /admin/approve/{id} → approve an item (make it public)
 *   POST /delete/{id}        → delete an item permanently
 */
@Controller
public class AdminController {

    private final ItemService itemService;

    @Autowired
    public AdminController(ItemService itemService) {
        this.itemService = itemService;
    }

    // =========================================================
    // MARK ITEM AS COLLECTED (Admin only)
    // POST /admin/collect/{id}
    // =========================================================
    @PostMapping("/admin/collect/{id}")
    public String collectItem(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        itemService.markCollected(id);
        redirectAttributes.addFlashAttribute("successMessage",
                "✅ Item has been marked as collected and will no longer appear in public view.");
        return "redirect:/admin";
    }

    // =========================================================
    // APPROVE ITEM (Admin only)
    // POST /admin/approve/{id}
    // =========================================================
    @PostMapping("/admin/approve/{id}")
    public String approveItem(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        String title = itemService.getItemById(id)
                .map(item -> item.getTitle())
                .orElse("Item");

        itemService.approveItem(id);

        redirectAttributes.addFlashAttribute("successMessage",
                "✅ '" + title + "' has been approved and is now visible to the public.");

        return "redirect:/admin";
    }

    // =========================================================
    // DELETE ITEM (Admin only or Reporter)
    // POST /delete/{id}
    // =========================================================
    @PostMapping("/delete/{id}")
    public String deleteItem(
            @PathVariable Long id,
            @RequestParam(value = "from", required = false, defaultValue = "admin") String from,
            jakarta.servlet.http.HttpSession session,
            RedirectAttributes redirectAttributes) {

        boolean isAdmin = (session != null && Boolean.TRUE.equals(session.getAttribute("isAdmin")));
        boolean isUser = (session != null && Boolean.TRUE.equals(session.getAttribute("isUser")));
        String username = (session != null) ? (String) session.getAttribute("username") : null;

        java.util.Optional<com.university.lostandfound.entity.Item> itemOpt = itemService.getItemById(id);
        if (itemOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("deleteMessage", "❌ Item not found.");
            return from.equals("dashboard") ? "redirect:/dashboard" : "redirect:/admin";
        }

        com.university.lostandfound.entity.Item item = itemOpt.get();

        // Security check: Only Admin OR the user who reported the item can delete it
        if (!isAdmin && (!isUser || item.getReportedBy() == null || !item.getReportedBy().equals(username))) {
            redirectAttributes.addFlashAttribute("errorMsg", "❌ You are not authorized to delete this item.");
            return from.equals("dashboard") ? "redirect:/dashboard" : "redirect:/login?error=unauthorized";
        }

        itemService.deleteItem(id);

        redirectAttributes.addFlashAttribute("deleteMessage",
                "🗑️ '" + item.getTitle() + "' has been permanently deleted.");

        return from.equals("dashboard") ? "redirect:/dashboard" : "redirect:/admin";
    }
@GetMapping({"/admin", "/admin/"})
public String adminDashboard(@RequestParam(value = "filter", required = false) String filter,
        jakarta.servlet.http.HttpSession session,
        org.springframework.ui.Model model) {
    // Populate stats
    model.addAttribute("items", itemService.getAdminItems(filter));
    model.addAttribute("currentFilter", filter != null ? filter : "");
    model.addAttribute("approvedCount", itemService.countAllApproved());
    model.addAttribute("pendingCount", itemService.countPending());
    model.addAttribute("lostCount", itemService.countLost());
    model.addAttribute("foundCount", itemService.countFound());
    // Admin display name
    String adminName = (String) session.getAttribute("adminName");
    model.addAttribute("adminName", adminName != null ? adminName : "Admin");
    return "admin"; // → templates/admin.html
}
}
