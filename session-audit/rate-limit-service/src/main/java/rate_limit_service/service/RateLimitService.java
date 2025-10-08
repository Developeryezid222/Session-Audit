package rate_limit_service.service;

import org.springframework.data.redis.core.RedisTemplate;

import java.time.Duration;

public class RateLimitService {
    private RedisTemplate<String, Object> redisTemplate;
    private static final int Max_Requests_Per_Minute = 10;
    private static final long Windows_Seconds = 60;

    public RateLimitService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isAllowed(String userId) {
        String key = "rate-limit" + userId;
        Long count = redisTemplate.opsForValue().increment(key);
        if(count == 1) {
            redisTemplate.expire(key, Duration.ofSeconds(Windows_Seconds));
        }
        return count <= Max_Requests_Per_Minute;
    }
}
