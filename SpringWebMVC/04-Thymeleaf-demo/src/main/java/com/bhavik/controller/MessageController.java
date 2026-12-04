package com.bhavik.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MessageController {

    @GetMapping("/msg")
    public String msg(@RequestParam String userName, Model model){
        model.addAttribute("name", userName);
        return "Hello";
    }
}
