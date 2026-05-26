package com.example.marketplace.controller;


import com.example.marketplace.entity.Product;
import com.example.marketplace.entity.Seller;
import com.example.marketplace.service.ProductService;
import jakarta.persistence.Entity;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/home")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public List<Product> Allitems()
    {
        return productService.getAllProducts();
    }

    @PostMapping("/product")
    public Product addingproduct(@RequestBody Product product)
    {
        return productService.addProduct(product);
    }

    @GetMapping("/search/{productName}")
    public List<Product> searchProducts(@PathVariable String productName)
    {
        return productService.searchProducts(productName);
    }

    @GetMapping("/category/{subitem}")
    public List<Product>  allsubitem(@PathVariable String subitem)
    {
        return productService.getByCategory(subitem);
    }

    @GetMapping("/sellers/{product}")
    public List<Seller> listofseller(@PathVariable String product)
    {
        return productService.getSellerProducts(product);
    }





}
