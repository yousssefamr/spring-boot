package com.example.springboot.controller;

import com.example.springboot.dto.UserDto;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping({"/{userId}/posts/{postId}", "/{userId}"})
    public ResponseEntity<String> userPost(
            @PathVariable Long userId,
            @PathVariable(required = false) Long postId
    ) {
        String response = "Fetched user with id: " + userId;
        if (postId != null) {
            response += " and post id: " + postId;
        }

        return ResponseEntity.ok(response);
    }


    @GetMapping("/{userId}/orders/{orderId}")
    public String userOrder(
            @PathVariable(name = "userId") Long customerId,
            @PathVariable Long orderId
    ) {
        return "Fetched user with id: " + customerId + " and order id: " + orderId;
    }

    @GetMapping("/{userId}/products/{productId}")
    public String userProduct(@PathVariable Map<String, Long> pathVariables) {
        return "Fetched user with id: " + pathVariables.get("userId") + " and product id: " + pathVariables.get("productId");
    }

    @GetMapping("/search")
    public String search(
            @RequestParam(required = false, defaultValue = "Guest") String name,
            @RequestParam(name = "gender") String sex
    ) {
        return "Fetched user with query params: " + name + ", gender: " + sex;
    }

    @GetMapping("/search/map")
    public String searchWithMap(
            @RequestParam Map<String, String> requestParams
    ) {
        return "Fetched user with query params: " + requestParams.get("name") + ", gender: " + requestParams.get("gender");
    }

    @GetMapping("/header")
    public String requestHeader(
            @RequestHeader("User-Agent") String userAgent,
            @RequestHeader(name = "User-Location", required = false, defaultValue = "Cairo") String userLocation
    ) {
        return "Received: " + userAgent + ", " + userLocation;
    }

    @GetMapping("/header/map")
    public String requestHeader(
            @RequestHeader Map<String, String> requestHeaders
    ) {
        return "Received: " + requestHeaders.get("User-Agent") + ", " + requestHeaders.get("User-Location");
    }

    @GetMapping("/header/http-header")
    public String requestHeader(
            @RequestHeader HttpHeaders requestHeaders
    ) {
        return "Received: " + requestHeaders.get("User-Agent") + ", " + requestHeaders.get("User-Location");
    }

    @PostMapping
    public String createUser(
            @RequestBody UserDto user
    ) {
        return "Created User with data: " + user.toString();
    }

    @PostMapping("/request-entity")
    public ResponseEntity<String> createUser(
            RequestEntity<UserDto> requestEntity
    ) {
        UserDto user = requestEntity.getBody();
        String path = requestEntity.getUrl().getPath();
        System.out.println("Path: " + path);
        String query = requestEntity.getUrl().getQuery();
        System.out.println("Query: " + query);
        System.out.println("Headers: ");
        requestEntity.getHeaders().forEach((s, strings) -> System.out.println(s + ": " + strings));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("Custom-Header", "Test")
                .body("Created User with data: " + user);
    }

}
