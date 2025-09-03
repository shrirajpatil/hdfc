//package com.example.hdfc.auth.controller;
//
//import com.example.hdfc.auth.util.CsvLogger;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.http.*;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.*;
//
//@RestController
//@RequestMapping("/mock-auth")
//public class MockAuthController {
//
//    private static final Logger _logger = LoggerFactory.getLogger(MockAuthController.class);
//
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
//        String username = request.get("username");
//        _logger.info("Login attempt for user: {}", username);
//        CsvLogger.logEvent("INFO", "Login attempt for user", username);
//
//        String token = UUID.randomUUID().toString();
//        _logger.info("Token generated: {}", token);
//        CsvLogger.logEvent("INFO", "Token generated", token);
//
//        return ResponseEntity.ok(Map.of("token", token));
//    }
//
//    @PostMapping("/logout")
//    public ResponseEntity<?> logout(@RequestHeader("Authorization") String token) {
//        _logger.info("Logout requested for token: {}", token);
//        CsvLogger.logEvent("INFO", "Logout requested for token", token);
//
//        return ResponseEntity.ok(Map.of("message", "Logged out"));
//    }
//
//    @GetMapping("/auth")
//    public ResponseEntity<?> validate(@RequestHeader("Authorization") String token) {
//        if (token == null || token.isBlank()) {
//            _logger.warn("Invalid token access attempt");
//            CsvLogger.logEvent("WARN", "Invalid token access attempt", "null or blank");
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token");
//        }
//
//        _logger.info("Token validated: {}", token);
//        CsvLogger.logEvent("INFO", "Token validated", token);
//
//        return ResponseEntity.ok(Map.of("valid", true));
//    }
//}


package com.example.hdfc.auth.controller;

import com.example.hdfc.auth.util.CsvLogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/mock-auth")
public class MockAuthController {

    private static final Logger _logger = LoggerFactory.getLogger(MockAuthController.class);

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        _logger.info("Login attempt for user: {}", username);
        CsvLogger.logEvent("INFO", "Login attempt for user", username);

        String token = UUID.randomUUID().toString();
        _logger.info("Token generated: {}", token);
        CsvLogger.logEvent("INFO", "Token generated", token);

        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String token) {
        _logger.info("Logout requested for token: {}", token);
        CsvLogger.logEvent("INFO", "Logout requested for token", token);

        return ResponseEntity.ok(Map.of("message", "Logged out"));
    }

    @GetMapping("/auth")
    public ResponseEntity<?> validate(@RequestHeader("Authorization") String token) {
        if (token == null || token.isBlank()) {
            _logger.warn("Invalid token access attempt");
            CsvLogger.logEvent("WARN", "Invalid token access attempt", "null or blank");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token");
        }

        _logger.info("Token validated: {}", token);
        CsvLogger.logEvent("INFO", "Token validated", token);

        return ResponseEntity.ok(Map.of("valid", true));
    }
}