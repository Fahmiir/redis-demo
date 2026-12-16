package com.example.redis_demo.controller;

import com.example.redis_demo.model.Customer;
import com.example.redis_demo.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<String> save(@RequestBody Customer customer) {
        customerService.save(customer);
        return ResponseEntity.ok("Customer saved to Redis");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> get(@PathVariable String id) {

        Object customer = customerService.findById(id);

        if(customer == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(customer);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {

        customerService.delete(id);

        return ResponseEntity.noContent().build();
    }

}
