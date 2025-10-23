package com.example.demopegasystem.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {
    @GetMapping("/")
    public String getIndexPage() {
        return "index";
    }

    @GetMapping("/create")
    public String getCreatePage() {
        return "create";
    }
}
