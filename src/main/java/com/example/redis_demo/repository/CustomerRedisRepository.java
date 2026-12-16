package com.example.redis_demo.repository;

import com.example.redis_demo.model.Customer;
import org.springframework.data.repository.CrudRepository;

public interface CustomerRedisRepository extends CrudRepository<Customer,String> {
}
