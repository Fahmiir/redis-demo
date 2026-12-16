package com.example.redis_demo.controller;

import com.example.redis_demo.model.LeaderBoardRequest;
import com.example.redis_demo.service.RedisSortedSetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/redis/sorted-set")
@RequiredArgsConstructor
public class RedisSortedSetController {


    private final RedisSortedSetService redisSortedSetService;

    @PostMapping
    public ResponseEntity<String> addScore(
            @RequestBody LeaderBoardRequest request) {

        redisSortedSetService.addScore(
                request.getUsername(),
                request.getScore()
        );

        return ResponseEntity.ok("Score berhasil disimpan");
    }

    @GetMapping
    public ResponseEntity<Set<Object>> getLeaderboard() {

        return ResponseEntity.ok(
                redisSortedSetService.getLeaderboard()
        );
    }

    @DeleteMapping("/{username}")
    public ResponseEntity<String> removeUser(
            @PathVariable String username) {

        redisSortedSetService.removeUser(username);

        return ResponseEntity.ok("User berhasil dihapus");
    }

}
