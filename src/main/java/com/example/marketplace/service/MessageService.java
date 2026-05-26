package com.example.marketplace.service;

import com.example.marketplace.entity.Message;
import com.example.marketplace.entity.User;
import com.example.marketplace.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    // Save Message
    public Message saveMessage(Message message) {

        return messageRepository.save(message);
    }

    // Get Messages Between Users
    public List<Message> getConversation(
            User sender,
            User receiver
    ) {

        return messageRepository
                .findBySenderAndReceiver(sender, receiver);
    }
}