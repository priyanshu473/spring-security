package com.security.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DemoController {
    @GetMapping("/")
    public String showHome() {
        return "home";   // home.html file
    }

    @GetMapping("/cricketer")
    public String showCricketer() {
        return "cricketer";
    }

    @GetMapping("/admin")
    public String showAdmin() {
        return "admin";
    }

    @GetMapping("/user")
    public String showUser() {
        return "user";
    }
}