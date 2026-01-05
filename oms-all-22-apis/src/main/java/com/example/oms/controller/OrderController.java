package com.example.oms.controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
 @PostMapping public String place(){return "Order placed";}
 @GetMapping("/{id}") public String get(){return "Order details";}
 @GetMapping("/user/{userId}") public String byUser(){return "User orders";}
 @PatchMapping("/{id}/cancel") public String cancel(){return "Cancelled";}
 @PatchMapping("/{id}/status") public String status(){return "Status updated";}
}
