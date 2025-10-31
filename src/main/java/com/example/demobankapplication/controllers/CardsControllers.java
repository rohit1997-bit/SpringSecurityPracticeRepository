package com.example.demobankapplication.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CardsControllers {

    @GetMapping("/myCards")
    public String getCardDetails(){

      return "getting the card details from the DB";
    }
}