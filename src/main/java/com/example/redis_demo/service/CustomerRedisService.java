package com.example.redis_demo.service;

import com.example.redis_demo.model.Customer;
import com.example.redis_demo.repository.CustomerRedisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerRedisService {

    private final CustomerRedisRepository customerRedisRepository;

    @CachePut(value="customers",key="#customer.id")
    public Customer save(Customer customer) {
        return customerRedisRepository.save(customer);
    }

    @Cacheable(value="customers", key="#id",unless = "#result == null")
    public Optional<Customer> findById(String id) {
        System.out.println("MENGAMBIL DATA DARI REPOSITORY");

        return customerRedisRepository.findById(id);
    }

    public Iterable<Customer> findAll() {
        return customerRedisRepository.findAll();
    }

    @CacheEvict(value = "customers", key = "#id")
    public void deleteById(String id) {

        System.out.println("DELETE CUSTOMER DARI REPOSITORY");

        customerRedisRepository.deleteById(id);
    }

    @CachePut(value="customers", key= "#customer.id")
    public Customer update(Customer customer) {
        System.out.println("UPDATE CUSTOMER DARI REPOSITORY");
        return customerRedisRepository.save(customer);
    }

}
