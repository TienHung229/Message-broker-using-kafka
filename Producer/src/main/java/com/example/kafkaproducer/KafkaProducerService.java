package com.example.kafkaproducer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    @Autowired
    private KafkaTemplate<String, User> kafkaTemplate;

    private final String TOPIC = "user-topic";

    public void sendUser(User user) {
        kafkaTemplate.send(TOPIC, user);
    }
}
