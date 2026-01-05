package com.example.oms.controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
 @PostMapping("/{orderId}") public String pay(){return "Payment done";}
 @GetMapping("/{orderId}") public String status(){return "Payment status";}
 @PostMapping("/retry/{orderId}") public String retry(){return "Retry done";}
}
