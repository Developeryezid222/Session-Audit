package rate_limit_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.RequestParam;
import rate_limit_service.service.RateLimitService;

public class RateLimitController {
    private final RateLimitService limitService;

    public RateLimitController(RateLimitService limitService) {
        this.limitService = limitService;
    }

    public ResponseEntity<String> chetRateLimit(@RequestParam String userId) {
        if(limitService.isAllowed(userId)) {
            return ResponseEntity.ok("Request Allowed");
        }else {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body("Rate limit exceeded");
        }
    }
}
