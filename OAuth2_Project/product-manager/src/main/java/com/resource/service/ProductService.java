package com.resource.service;

import com.resource.entity.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    private List<Product> list = new ArrayList<>();

    public ProductService() {
        list.add(
                Product.builder()
                        .name("Demo Product 1")
                        .productId(UUID.randomUUID().toString())
                        .description("This is demo product 1")
                        .price(32323.34)
                .build()
        );
    }

    // create
    public Product add(Product product){
        product.setProductId(UUID.randomUUID().toString());
        list.add(product);
        return product;
    }

    // get All
    public List<Product> getAll(){
        return list;
    }

    // delete product

    public void delete(String id){
        list.removeIf(product -> product.getProductId().equals(id));
    }
}
