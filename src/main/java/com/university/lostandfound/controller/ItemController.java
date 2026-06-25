package com.university.lostandfound.controller;

import com.university.lostandfound.entity.Item;
import com.university.lostandfound.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Item Controller — public-facing routes.
 *
 * Routes:
 *   GET  /        → home page (only APPROVED items shown)
 *   GET  /add     → show "Report Item" form
 *   POST /add     → save item as PENDING (awaiting admin approval)
 */
@Controller
@RequestMapping("/")
public class ItemController {

    private final ItemService itemService;

    @Autowired
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    // =========================================================
    // HOME PAGE — Public view (approved items only)
    // GET /
    // GET /?filter=LOST
    // GET /?filter=FOUND
    // =========================================================
    @GetMapping
    public String homePage(
            @RequestParam(value = "filter", required = false) String filter,
            @RequestParam(value = "search", required = false) String search,
            Model model) {

        // Public only sees approved items
        model.addAttribute("items", itemService.getPublicItems(filter, search));
        model.addAttribute("currentFilter", filter != null ? filter : "");
        model.addAttribute("search", search != null ? search : "");

        // Stats (only approved items count for public)
        model.addAttribute("totalCount",  itemService.countAllApproved());
        model.addAttribute("lostCount",   itemService.countLost());
        model.addAttribute("foundCount",  itemService.countFound());

        return "index";
    }

    // =========================================================
    // ADD ITEM FORM
    // GET /add
    // =========================================================
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("item", new Item());
        return "add-item";
    }

    // =========================================================
    // SUBMIT NEW ITEM — saved as PENDING (approved=false)
    // POST /add
    // =========================================================
    @PostMapping("/add")
    public String addItem(
            @Valid @ModelAttribute("item") Item item,
            BindingResult bindingResult,
            jakarta.servlet.http.HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "add-item";
        }

        String username = null;
        String redirectUrl = "redirect:/";

        if (session != null) {
            if (Boolean.TRUE.equals(session.getAttribute("isAdmin"))) {
                username = (String) session.getAttribute("adminName");
            } else if (Boolean.TRUE.equals(session.getAttribute("isUser"))) {
                username = (String) session.getAttribute("username");
                redirectUrl = "redirect:/dashboard"; // user goes back to dashboard
            }
        }

        // Saved with approved=false by the service (pending admin review)
        itemService.saveItem(item, username);

        redirectAttributes.addFlashAttribute("successMessage",
                "✅ Your report for '" + item.getTitle() + "' has been submitted! " +
                "It will appear on the board after admin approval.");

        return redirectUrl;
    }
}
