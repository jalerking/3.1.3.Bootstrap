package ru.kata.spring.boot_security.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.kata.spring.boot_security.demo.entities.User;
import ru.kata.spring.boot_security.demo.services.AdminUserService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminUserService adminUserService;

    @Autowired
    public AdminController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    @GetMapping
    public String getAdminDashboard(Model model) {
        model.addAttribute("users", adminUserService.findAll());
        model.addAttribute("roles", adminUserService.findAllRoles());
        model.addAttribute("newUser", new User());

        return "admin/dashboard";
    }
}