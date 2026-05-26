

package com.example.marketplace.service;

import com.example.marketplace.entity.Seller;
import com.example.marketplace.repository.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SellerService {

    @Autowired
    private SellerRepository sellerRepository;

    // Create Seller Profile
    public Seller createSeller(Seller seller) {

        return sellerRepository.save(seller);
    }

    // Get Seller By User
//    public Seller getSellerByUser(Long user) {
//
//        return sellerRepository
//                .findByUser(user)
//                .orElseThrow(() ->
//                        new RuntimeException("Seller not found"));
//    }
}