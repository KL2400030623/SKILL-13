package com.example.backend;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")   // ⭐ ADD THIS LINE
public class HelloController {

    @GetMapping("/api/test")
    public String test() {
        return "Backend Working!";
    }
}