package com.example.marketplace.repository;

import com.example.marketplace.entity.Seller;
import com.example.marketplace.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SellerRepository
        extends JpaRepository<Seller, Long> {

    Optional<Seller> findByUser(User user);
}