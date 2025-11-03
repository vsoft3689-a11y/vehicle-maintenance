package com.vehicle.maintenance.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // this will map to login.html
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "redirect:/index.html";
    }
}
