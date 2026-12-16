package com.example.redis_demo.controller;

import com.example.redis_demo.service.RedisSetService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.cdi.Eager;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/redis/set")
@RequiredArgsConstructor
public class RedisController {

    private final RedisSetService redisSetService;

    @PostMapping
    public ResponseEntity<String> addNotification(@RequestBody String notification){
        redisSetService.addNotification(notification);
        return ResponseEntity.ok("Notification berhasil ditambahkan");
    }

    @GetMapping
    public ResponseEntity<Set<Object>> getNotifications(){
        return ResponseEntity.ok(redisSetService.getNotifications());
    }

    @DeleteMapping
    public ResponseEntity<String> removeNotification(@RequestBody String notification){
        redisSetService.removeNotification(notification);
        return ResponseEntity.ok("Notification berhasil dihapus");
    }

    @GetMapping("/check")
    public ResponseEntity<Boolean> hasNotification(@RequestParam String notification){
        return ResponseEntity.ok(redisSetService.hasNotification(notification));
    }


}
