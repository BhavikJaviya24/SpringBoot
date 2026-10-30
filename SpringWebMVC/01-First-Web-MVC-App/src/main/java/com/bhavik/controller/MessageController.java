package com.bhavik.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MessageController {
    @GetMapping( "/msg" )
    public String getMessage(){
        return "Hello"; // --> this is logical name
                        // prefix + logical name + suffix
    }
}
