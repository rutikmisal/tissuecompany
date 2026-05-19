package com.tissue.tissuecompany.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/admin-ui")
    public String admin(jakarta.servlet.http.HttpSession session) {
        if (session.getAttribute("ADMIN_LOGGED_IN") == null) {
            return "redirect:/admin-login";
        }
        return "admin";
    }

    @GetMapping("/admin-login")
    public String adminLogin() {
        return "admin-login";
    }

    @org.springframework.web.bind.annotation.PostMapping("/admin-login")
    public String doAdminLogin(@org.springframework.web.bind.annotation.RequestParam String password, jakarta.servlet.http.HttpSession session, org.springframework.ui.Model model) {
        if ("rmadmin123".equals(password)) {
            session.setAttribute("ADMIN_LOGGED_IN", true);
            return "redirect:/admin-ui";
        }
        model.addAttribute("error", "Invalid password");
        return "admin-login";
    }

    @GetMapping("/admin-logout")
    public String adminLogout(jakarta.servlet.http.HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @GetMapping("/customer-dashboard")
    public String customerDashboard() {
        return "customer-dashboard";
    }

    @GetMapping("/bulk-order")
    public String bulkOrder() {
        return "bulk-order";
    }

    @GetMapping("/catalog")
    public String catalog() {
        return "catalog";
    }

    @GetMapping("/portal")
    public String portal() {
        return "portal";
    }

    @GetMapping("/download-catalog")
    public String downloadCatalog() {
        return "catalog-brochure";
    }
}