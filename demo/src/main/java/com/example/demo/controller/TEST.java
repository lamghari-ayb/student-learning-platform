package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TEST {

    @GetMapping("/")
    public String home() {
        return "OK WORKING";
    }
}