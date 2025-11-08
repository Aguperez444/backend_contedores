package com.tp.contenedores.infrastructure.web.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
    @GetMapping("/public/hello")
    public String publicHello() {
        return "Público ✅";
    }

    @GetMapping("/secure/hello")
    public String secureHello() {
        return "Protegido ✅";
    }

    @GetMapping("/admin/hello")
    public String adminHello() {
        return "Admin ✅";
    }
}
