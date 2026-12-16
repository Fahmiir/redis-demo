package com.example.redis_demo.controller;

import com.example.redis_demo.service.RedisListService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/redis/list")
@RequiredArgsConstructor
public class RedisListController {

    private final RedisListService redisListService;

    @PostMapping
    public ResponseEntity<String> addActivity(@RequestBody String activity){
        redisListService.addActivity(activity);
        return ResponseEntity.ok("Activity Berhasil Disimpan");
    }

    @GetMapping
    public ResponseEntity<List<Object>> getActivities(){
        return ResponseEntity.ok(redisListService.getActivities());
    }

    @DeleteMapping("/oldest")
    public ResponseEntity<Object> getOldestActivities(){
        Object activity = redisListService.getOldestActivities();
        return ResponseEntity.ok(activity);
    }

}
