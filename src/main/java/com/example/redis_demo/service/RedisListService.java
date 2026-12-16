package com.example.redis_demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RedisListService {

    private final RedisTemplate<String, Object> redisTemplate;

    private static final String KEY = "customer:001:activities"; // Variabel KEY digunakan sebagai nama key Redis untuk menyimpan aktivitas Customer.

    //menambahkan aktivitas ke bagian belakang list
    public void addActivity(String activity){
        redisTemplate.opsForList().rightPush(KEY,activity);
    }

    //mengambil seluruh aktivitas
    public List<Object> getActivities(){
        return redisTemplate.opsForList().range(KEY, 0, -1);
    }

    //mengambil dan menghapus aktivitas paling awal
    public Object getOldestActivities(){
        return redisTemplate.opsForList().leftPop(KEY);
    }

}
