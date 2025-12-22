package com.royaltable.controller;

import com.royaltable.entity.Admin;
import com.royaltable.entity.Reservation;
import com.royaltable.entity.RestaurantTable;
import com.royaltable.repository.RestaurantTableRepository;
import com.royaltable.service.AdminService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private RestaurantTableRepository tableRepo;

    // ---------- REGISTER ----------
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("admin", new Admin());
        return "admin-register";
    }

    @PostMapping("/register")
    public String processRegister(@ModelAttribute Admin admin) {
        adminService.register(admin);
        return "redirect:/admin/login";
    }

    // ---------- LOGIN ----------
    @GetMapping("/login")
    public String showLoginForm() {
        return "admin-login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String adminId,
                               @RequestParam String password,
                               HttpSession session,
                               Model model) {
        Admin admin = adminService.login(adminId, password);
        if (admin == null) {
            model.addAttribute("error", "Invalid Admin ID or Password");
            return "admin-login";
        }
        session.setAttribute("admin", admin);
        return "redirect:/admin/dashboard";
    }

    // ---------- DASHBOARD ----------
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("reservation", new Reservation());
        List<RestaurantTable> tables = tableRepo.findAll();
        model.addAttribute("tables", tables);

        return "admin-dashboard";
    }

    // ---------- BOOK TABLE ----------
    @PostMapping("/book")
    public String bookTable(@ModelAttribute Reservation reservation,
                            @RequestParam Integer tableNumber) {

        adminService.bookTable(reservation, tableNumber);
        return "redirect:/admin/dashboard?success";
    }
}
