
package com.example.oms.service;

import com.example.oms.entity.Product;
import com.example.oms.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product create(Product p) { return repo.save(p); }
    public List<Product> all() { return repo.findAll(); }
    public Product byId(UUID id) { return repo.findById(id).orElseThrow(); }
}
