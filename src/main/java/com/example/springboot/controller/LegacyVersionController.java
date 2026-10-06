package com.example.springboot.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/legacy/versions")
public class LegacyVersionController {

    @GetMapping({"", "/", "v1"})
    public ResponseEntity<String> v1PathVariable() {
        return ResponseEntity.ok("Response from v1PathVariable API 1.0.0 (default)");
    }

    @GetMapping("v2")
    public ResponseEntity<String> v2PathVariable() {
        return ResponseEntity.ok("Response from v2PathVariable API 2.0.0");
    }

    @GetMapping(params = "version=1")
    public ResponseEntity<String> v1RequestParameter() {
        return ResponseEntity.ok("Response from v1RequestParameter API 1.0.0");
    }

    @GetMapping(params = "version=2")
    public ResponseEntity<String> v2RequestParameter() {
        return ResponseEntity.ok("Response from v2RequestParameter API 2.0.0");
    }

    @GetMapping(headers = "X-API-VERSION=1")
    public ResponseEntity<String> v1RequestHeader() {
        return ResponseEntity.ok("Response from v1RequestHeader API 1.0.0");
    }

    @GetMapping(headers = "X-API-VERSION=2")
    public ResponseEntity<String> v2RequestHeader() {
        return ResponseEntity.ok("Response from v2RequestHeader API 2.0.0");
    }

    @GetMapping(produces = "application/vnd.myapp.v1+json")
    public ResponseEntity<String> v1MediaType() {
        return ResponseEntity.ok("Response from v1MediaType API 1.0.0");
    }

    @GetMapping(produces = "application/vnd.myapp.v2+json")
    public ResponseEntity<String> v2MediaType() {
        return ResponseEntity.ok("Response from v2MediaType API 2.0.0");
    }
}
