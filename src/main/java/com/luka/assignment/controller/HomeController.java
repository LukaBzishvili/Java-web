package com.luka.assignment.controller;

import com.luka.assignment.config.AppProperties;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final AppProperties appProperties;

    public HomeController(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", appProperties.getTitle());
        return "index";
    }
}