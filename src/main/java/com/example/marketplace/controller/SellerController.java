package com.example.marketplace.controller;

import com.example.marketplace.entity.Seller;
import com.example.marketplace.service.ProductService;
import com.example.marketplace.service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping("/seller")
public class SellerController {

    @Autowired
    private SellerService sellerservice;

    @PostMapping("/")
    public Seller sellerdetails(@RequestBody Seller seller)
    {
        return sellerservice.createSeller(seller);
    }

}
