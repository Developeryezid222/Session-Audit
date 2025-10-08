package session_processor.service;


import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import session_processor.model.SessionEvent;

import java.time.Duration;

@Service
public class SessionConsumerService {
    private final RedisTemplate<String, Object> redisTemplate;
    private static final long SESSION_TTL_SECONDS = 3600; // 1 hour

    public SessionConsumerService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @KafkaListener(topics = "session-events", groupId = "session-processor-group")
    public void consumeSessionEvent(SessionEvent event) {
        String key = "session:" + event.userId();
        redisTemplate.opsForValue().set(key, event.timestamp().toString(), Duration.ofSeconds(SESSION_TTL_SECONDS));
    }
}
