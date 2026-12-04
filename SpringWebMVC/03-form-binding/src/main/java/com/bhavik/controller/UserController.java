package com.bhavik.controller;

import com.bhavik.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {
    @GetMapping("/form")
    public String showForm(Model model) {
        User u = new User();
        model.addAttribute("user", u);
        //model.addAttribute("user", new User()); //sending model object
        return "User";  //User.jsp
    }

    @PostMapping("/register")   //              key in model
    public String handleRegister(@ModelAttribute User user) { //first parameter to store form inputs into model object's user
                        // @ModelAttribute("user") User x;
        return "UserDetails";
    }
}
