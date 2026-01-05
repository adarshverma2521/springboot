package com.example.oms.controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
 @GetMapping("/orders") public String orders(){return "All orders";}
 @GetMapping("/products/low-stock") public String low(){return "Low stock";}
 @GetMapping("/metrics") public String metrics(){return "Metrics";}
}
