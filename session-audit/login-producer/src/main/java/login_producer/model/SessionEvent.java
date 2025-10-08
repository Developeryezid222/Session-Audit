package login_producer.model;

import java.time.Instant;

public record SessionEvent (String userId, Instant timeststamp){
}
