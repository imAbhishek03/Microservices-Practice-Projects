package com.resource.controller;

import com.resource.entity.Product;
import com.resource.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // create products
    @PostMapping
    public Product createProduct(@RequestBody Product product){
        return productService.add(product);
    }

    // get products
    @GetMapping
    public List<Product> getAll(){
        return productService.getAll();
    }

    // delete products
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable String id){
        productService.delete(id);
    }

}
