package com.example.redis_demo.controller;

import com.example.redis_demo.model.Customer;
import com.example.redis_demo.repository.CustomerRedisRepository;
import com.example.redis_demo.service.CustomerRedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/repository/customers")
@RequiredArgsConstructor
public class CustomerRedisController {

    private final CustomerRedisService customerRedisService;

    @PostMapping
    public ResponseEntity<Customer> save(@RequestBody Customer customer){

        Customer savedCustomer = customerRedisService.save(customer);
        return ResponseEntity.ok().body(savedCustomer);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> findById(@PathVariable String id){

        return customerRedisService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<Iterable<Customer>> findAll(){
        return ResponseEntity.ok().body(customerRedisService.findAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id){

        customerRedisService.deleteById(id);

        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Customer> update(@RequestBody Customer customer){

        Customer updatedCustomer = customerRedisService.update(customer);

        return ResponseEntity.ok(updatedCustomer);
    }

}
