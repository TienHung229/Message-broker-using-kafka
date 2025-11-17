package com.example.kafkaproducer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class ProducerController {
    @Autowired
    private KafkaProducerService service;

    @PostMapping("/send")
    public String sendUser(@RequestBody User user) {
        service.sendUser(user);
        return "User sent to Kafka topic";
    }
}
