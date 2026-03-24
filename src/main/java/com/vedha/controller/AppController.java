package com.vedha.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {

    @GetMapping("/")
    public String redirect() {

        return "redirect:/swagger-ui.html";
    }
}
