package com.example.demobankapplication.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NoticesController {

    @GetMapping("/notices")
    public String getLoanDetails(){
        return "getting the notices details from the DB";
    }
}
