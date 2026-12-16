package com.example.redis_demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class RedisSetService {

    private final RedisTemplate<String, Object> redisTemplate;

    private static final String KEY = "customer:001:notifications";

    //menambahkan jenis notifikasi
    public void addNotification(String notification){
        redisTemplate.opsForSet().add(KEY, notification);
    }

    //mengambil semua jenis notifikasi
    public Set<Object> getNotifications(){
        return redisTemplate.opsForSet().members(KEY);
    }

    //menghapus semua jenis notifikasi
    public void removeNotification(String notification){
        redisTemplate.opsForSet().remove(KEY, notification);
    }

    //memeriksa apakah notifikasi sudah terdaftar
    public boolean hasNotification(String notification){
        return Boolean.TRUE.equals(redisTemplate.opsForSet().isMember(KEY, notification));
    }

}
