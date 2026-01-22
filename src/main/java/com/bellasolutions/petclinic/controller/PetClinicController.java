package com.bellasolutions.petclinic.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PetClinicController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Dr. Shawn's Pet Clinic Application";
    }

    @GetMapping("/health")
    public String health() {
        return "Pet Clinic Application is running successfully!";
    }
}