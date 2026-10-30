package com.bhavik.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MessageController {

    @GetMapping("/msg")
    public String getMessage(@RequestParam String username, Model model) {
        model.addAttribute("username", username);
        return "Hello";
    }
}
