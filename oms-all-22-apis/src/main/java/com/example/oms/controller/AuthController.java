package com.example.oms.controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
 @PostMapping("/register") public String register(){return "Registered";}
 @PostMapping("/login") public String login(){return "Logged in";}
}
