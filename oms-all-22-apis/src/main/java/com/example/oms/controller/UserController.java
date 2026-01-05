package com.example.oms.controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
 @GetMapping("/me") public String me(){return "Me";}
 @GetMapping("/{id}") public String user(){return "User";}
}
