
package com.example.oms.controller;

import com.example.oms.entity.Product;
import com.example.oms.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) { this.service = service; }

    @PostMapping public Product create(@RequestBody Product p){ return service.create(p); }
    @GetMapping public List<Product> all(){ return service.all(); }
    @GetMapping("/{id}") public Product one(@PathVariable UUID id){ return service.byId(id); }
    @PutMapping("/{id}") public Product update(@PathVariable UUID id,@RequestBody Product p){
        Product e=service.byId(id);
        e.setName(p.getName()); e.setPrice(p.getPrice()); e.setStock(p.getStock());
        return service.create(e);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable UUID id){
        Product e=service.byId(id); e.setActive(false); service.create(e);
    }
    @PatchMapping("/{id}/stock") public Product stock(@PathVariable UUID id,@RequestParam int stock){
        Product e=service.byId(id); e.setStock(stock); return service.create(e);
    }
}
