package login_producer.controller;


import login_producer.model.SessionEvent;
import login_producer.service.KafkaProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
public class LoginController {
    private final KafkaProducerService kafkaProducerService;

    public LoginController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> loginRequest) {
        try {
            String userId = loginRequest.get("userId");
            if (userId == null || userId.isEmpty()) {
                return ResponseEntity.badRequest().body("User ID is required");
            }
            SessionEvent event = new SessionEvent(userId, Instant.now());
            kafkaProducerService.sendSessionEvent(event);
            return ResponseEntity.ok("Login successful, event sent");
        } catch (Exception e) {
            e.printStackTrace(); // para ver el error en consola
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Internal error: " + e.getMessage());
        }
      }
    }

