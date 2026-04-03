package com.security.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/ShowMyLoginPage")
    public String showMyLoginPage() {
        return "Plain-login";
    }
    @GetMapping("/noneed")
    public String noAccess() {
        return "denied";
    }

}
