package com.mundia.productservice.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demo")
@RequiredArgsConstructor
public class DemoController {

    @GetMapping("/")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("Bonjour tout le monde");
    }

    @GetMapping("/admin")
    public ResponseEntity<String> adminOnly() {
        return ResponseEntity.ok("Cette route nécessite un rôle ADMIN");
    }

    @GetMapping("/user")
    public ResponseEntity<String> userOnly() {
        return ResponseEntity.ok("Cette route nécessite un rôle USER");
    }
}