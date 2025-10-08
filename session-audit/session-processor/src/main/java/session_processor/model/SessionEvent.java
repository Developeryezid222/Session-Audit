package session_processor.model;

import java.time.Instant;

public record SessionEvent (String userId, Instant timestamp){
}
