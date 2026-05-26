package com.example.marketplace.repository;

import com.example.marketplace.entity.Message;
import com.example.marketplace.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository
        extends JpaRepository<Message, Long> {

    List<Message> findBySenderAndReceiver(
            User sender,
            User receiver
    );
}