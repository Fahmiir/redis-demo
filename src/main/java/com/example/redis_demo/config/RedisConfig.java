package com.example.redis_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
        RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();

        redisTemplate.setConnectionFactory(redisConnectionFactory); // Object ini bertugas menyediakan koneksi dari aplikasi Spring Boot menuju Redis Server.
        redisTemplate.setKeySerializer(new StringRedisSerializer()); // Mengatur Serializer Artinya, Redis key akan disimpan menggunakan format String.
        redisTemplate.setValueSerializer(new JacksonJsonRedisSerializer<>(Object.class)); //value akan diserialisasi menggunakan format JSON


        return redisTemplate;
    }

}

// class RedisConfig.java untuk mengonfigurasi koneksi dan cara Redis menyimpan data melalui Spring Boot.