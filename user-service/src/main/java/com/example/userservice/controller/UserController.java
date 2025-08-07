package com.example.userservice.controller;

import com.example.userservice.model.Customer;
import com.example.userservice.producer.CustomerEventProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private CustomerEventProducer eventProducer;

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody Customer customer) {
        eventProducer.sendCustomerCreatedEvent(customer);
        return ResponseEntity.ok("User created and event sent to Kafka");
    }
}