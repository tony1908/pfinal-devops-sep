package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumer {

    @Autowired
    private MessageRepository messageRepository;

    @KafkaListener(topics = "messages", groupId = "message-group")
    public void listen(String message) {
        System.out.println("Received message: " + message);
        
        Message messageEntity = new Message(message);
        messageRepository.save(messageEntity);
        
        System.out.println("Message saved to PostgreSQL: " + message);
    }
}