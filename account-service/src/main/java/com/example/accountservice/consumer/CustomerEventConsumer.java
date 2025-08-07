package com.example.accountservice.consumer;

import com.example.accountservice.model.Customer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class CustomerEventConsumer {

    @KafkaListener(topics = "${app.kafka.customer-topic}", groupId = "account-service-group")
    public void consumeCustomerCreatedEvent(Customer customer) {
        System.out.println("Account created for customer: " + customer.getName());
    }
}