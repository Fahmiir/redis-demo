package com.example.redis_demo.service;

import com.example.redis_demo.model.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final RedisTemplate<String, Object> redisTemplate;

    private static final String KEY = "customer:";

    public void save(Customer customer) {
        redisTemplate.opsForValue().set(KEY + customer.getId(), customer);
    }

    public Object findById(String id) {
        return redisTemplate.opsForValue().get(KEY + id);
    }

    public void delete(String id) {
        redisTemplate.delete(KEY + id);
    }
}
