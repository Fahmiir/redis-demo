package com.example.redis_demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class RedisSortedSetService {

    private final RedisTemplate<String, Object> redisTemplate;

    private static final String KEY = "leaderboard";

    // Menambahkan pengguna beserta score
    public void addScore(String username, double score) {
        redisTemplate.opsForZSet()
                .add(KEY, username, score);
    }

    // Mengambil leaderboard dari score tertinggi
    public Set<Object> getLeaderboard() {
        return redisTemplate.opsForZSet()
                .reverseRange(KEY, 0, -1);
    }

    // Menghapus pengguna dari leaderboard
    public void removeUser(String username) {
        redisTemplate.opsForZSet()
                .remove(KEY, username);
    }

}
