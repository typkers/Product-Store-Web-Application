package com.example.productstore;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/author")
    public String author() {
        return "author";
    }

    @GetMapping("/index")
    public String home() {
        return "index";
    }
}

