package com.example.demobankapplication.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoansControllers {

    @GetMapping("/myLoans")
    public String getLoanDetails(){
        return "getting the loan details from the DB";
    }
}
