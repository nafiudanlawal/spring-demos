package com.nafiu.restdemo.events;

import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {
    private final List<Product> products = List.of(
            new Product(100, 100, "standard", new BigDecimal("150.00")),
            new Product(100, 100, "vip", new BigDecimal("1500.00")),
            new Product(100, 101, "standard", new BigDecimal("120.00"))
    );

    public List<Product> findAll(){
        return products;
    }
    public Optional<Product> findById(int id){
        return products.stream().filter(product -> product.id() == id).findAny();
    }

    public List<Product> findEventById(int EventId){
        return products.stream().filter(product -> product.EventId() == EventId).toList();
    }
}
