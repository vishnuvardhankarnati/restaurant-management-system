package com.royaltable.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String home() {
        return "home";  // home.html
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/chefs")
    public String chefs() {
        return "chefs";
    }

    @GetMapping("/gallery")
    public String gallery() {
        return "gallery";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/login")
    public String loginOptions() {
        return "login"; // choose admin / waiter
    }
}
