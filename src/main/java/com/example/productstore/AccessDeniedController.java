package com.example.productstore;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccessDeniedController {

    @GetMapping("/access-denied")
    public String accessDenied(Model model) {
        model.addAttribute(
                "error",
                "This page is available only for users logged in as ADMIN."
        );
        return "access-denied";
    }
}