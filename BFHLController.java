package com.simran.bfhlapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/bfhl")
public class BFHLController {

    @PostMapping
    public ResponseEntity<?> bfhl(@RequestBody Map<String, Object> request) {
        return ResponseEntity.ok("API working");
    }
}
