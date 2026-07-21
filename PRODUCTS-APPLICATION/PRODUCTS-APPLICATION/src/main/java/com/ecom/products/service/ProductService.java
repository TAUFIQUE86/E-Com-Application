package com.ecom.products.service;

import com.ecom.products.dto.ProductRequest;
import com.ecom.products.dto.ProductResonse;
import com.ecom.products.entity.Product;
import com.ecom.products.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResonse createProduct(ProductRequest productRequest) {
        Product product = new Product();

        UpdateProductFromRequest(product, productRequest);
        Product savedProduct = productRepository.save(product);
        return mapToProductResponse(savedProduct);
    }

    private ProductResonse mapToProductResponse(Product savedProduct) {

        ProductResonse resonse = new ProductResonse();
        resonse.setId(savedProduct.getId());
        resonse.setName(savedProduct.getName());
        resonse.setCategory(savedProduct.getCategory());
        resonse.setDescription(savedProduct.getDescription());
        resonse.setImageUrl(savedProduct.getImageUrl());
        resonse.setStockQuantity(savedProduct.getStockQuantity());
        resonse.setPrice(savedProduct.getPrice());
        resonse.setActive(savedProduct.getActive());
        return  resonse;
    }

    private void UpdateProductFromRequest(Product product, ProductRequest productRequest) {
//        product.setId(productRequest.getId());
        product.setName(productRequest.getName());
        product.setCategory(productRequest.getCategory());
        product.setDescription(productRequest.getDescription());
        product.setImageUrl(productRequest.getImageUrl());
        product.setStockQuantity(productRequest.getStockQuantity());
        product.setPrice(productRequest.getPrice());
    }

    public Optional<ProductResonse> updateProduct(Long id, ProductRequest productRequest) {
       return  productRepository.findById(id)
               .map(ex -> {
                   UpdateProductFromRequest(ex, productRequest);
                   Product savedProdoct = productRepository.save(ex);
                   return  mapToProductResponse(savedProdoct);
               });
    }
}
