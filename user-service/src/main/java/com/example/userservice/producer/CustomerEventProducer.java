package com.example.userservice.producer;

import com.example.userservice.model.Customer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CustomerEventProducer {

    @Value("${app.kafka.customer-topic}")
    private String topic;

    private final KafkaTemplate<String, Customer> kafkaTemplate;

    public CustomerEventProducer(KafkaTemplate<String, Customer> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendCustomerCreatedEvent(Customer customer) {
        kafkaTemplate.send(topic, customer);
    }
}