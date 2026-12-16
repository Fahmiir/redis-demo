package com.example.redis_demo.controller;

import com.example.redis_demo.model.Customer;
import com.example.redis_demo.service.StringRedisService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/redis")
@RequiredArgsConstructor
public class StringRedisController {

    private final StringRedisService stringRedisService;

    @PostMapping("/{key}")
    public ResponseEntity<String> save (@PathVariable String key, @RequestBody String value) {

        stringRedisService.save(key, value);
        return ResponseEntity.ok("Data berhasil di simpan");
    }

    @GetMapping("/{key}")
    public ResponseEntity<String> get(@PathVariable String key) {

        String value = stringRedisService.get(key);

        if(value == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(value);
    }

    @DeleteMapping("/{key}")
    public ResponseEntity<String> delete(@PathVariable String key) {
        stringRedisService.delete(key);
        return ResponseEntity.ok("Data berhasil dihapus");
    }



}
