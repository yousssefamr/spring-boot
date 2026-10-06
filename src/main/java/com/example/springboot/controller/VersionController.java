package com.example.springboot.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("/api/verisons/{v}")
@RequestMapping("/api/versions")
public class VersionController {

    @GetMapping(version = "1.0")
    public ResponseEntity<String> v1() {
        return ResponseEntity.ok("Version 1.0.0");
    }

    @GetMapping(version = "2.0+")
    public ResponseEntity<String> v2() {
        return ResponseEntity.ok("Version 2.0.0");
    }

}
