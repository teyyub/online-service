package com.market.online.controller;

import com.market.online.dto.ProductDto;
import com.market.online.dto.ResponseApi;
import com.market.online.entity.Product;
import com.market.online.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseApi<Product> addProduct(@RequestBody ProductDto productDto) {
        Product product = productService.addProduct(productDto);
        return new ResponseApi<>("Product added successfully", product);
    }

    @GetMapping
    public ResponseApi<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return new ResponseApi<>("Products retrieved successfully", products);
    }
}
