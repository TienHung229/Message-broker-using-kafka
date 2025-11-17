package com.example.kafkaconsumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
    @KafkaListener(topics = "user-topic", groupId = "user-group")
    public void listen(User user) {
        System.out.println("Received user: " + user.getUserId() + " | " + user.getFirstName() + " " + user.getLastName());
    }
}
