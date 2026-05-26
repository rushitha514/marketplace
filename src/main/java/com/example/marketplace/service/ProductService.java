package com.example.marketplace.service;

import com.example.marketplace.entity.Product;
import com.example.marketplace.entity.Seller;
import com.example.marketplace.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Add Product
    public Product addProduct(Product product) {

        return productRepository.save(product);
    }


    // Get All Products
    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    // Search Product
    public List<Product> searchProducts(String keyword) {

        return productRepository
                .findByProductNameContainingIgnoreCase(keyword);
    }

    // Category Filter
    public List<Product> getByCategory(String category) {

        return productRepository.findByCategory(category);
    }

    // Get Seller Products
    public List<Seller> getSellerProducts(String productName) {
        List<Product> products=productRepository.findByProductNameContainingIgnoreCase(productName);
        if(products.isEmpty())
        {
            throw new RuntimeException("Product not found");
        }
        return products.get(0).getSellers();
    }
}
