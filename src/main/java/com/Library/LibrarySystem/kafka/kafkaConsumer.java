package com.Library.LibrarySystem.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class kafkaConsumer {
    @KafkaListener(topics = "library-user-events", groupId = "library-group")
    public void consume(String message) {
        System.out.println("Received from kafka:" + message);
    }
}
