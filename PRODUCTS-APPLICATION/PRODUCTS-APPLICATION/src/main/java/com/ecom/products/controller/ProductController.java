package com.ecom.products.controller;

import com.ecom.products.dto.ProductRequest;
import com.ecom.products.dto.ProductResonse;
import com.ecom.products.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {
    private final ProductService productService;

  // http://localhost:8081/api/v1/product/create
    @PostMapping("/create")
    public ResponseEntity<ProductResonse> createProduct(@RequestBody ProductRequest productRequest) {

        return new ResponseEntity<ProductResonse>(productService.createProduct(productRequest), HttpStatus.CREATED);

    }

    // http://localhost:8081/api/v1/product/create
    @PutMapping("/update/{id}")
    public ResponseEntity<ProductResonse> updateProduct(@RequestBody ProductRequest productRequest, @PathVariable Long id) {

        return productService.updateProduct(id,productRequest)
                .map(ResponseEntity::ok)
                .orElseGet(()-> ResponseEntity.notFound().build());

    }
}
