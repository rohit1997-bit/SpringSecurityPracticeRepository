package com.example.demobankapplication.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContactControllers {

    @GetMapping("/contact")
    public String getContactDetails(){
        return "Inquiry Details are saved to the DB";
    }
}
