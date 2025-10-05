package com.binary.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);

    @KafkaListener(topics = "deal.v1", groupId = "my-consumer-group")
    public void consume(String message) {
        logger.info("Consumed message: {}", message);
        // Process your message here
        processMessage(message);
    }

    private void processMessage(String message) {
        // Add your business logic here
        logger.info("Processing message: {}", message);
    }
}