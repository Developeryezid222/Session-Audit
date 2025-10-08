package login_producer.service;

import login_producer.model.SessionEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    private static final String TOPIC = "session-events";
    private final KafkaTemplate<String, SessionEvent> KafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, SessionEvent> kafkaTemplate) {
        KafkaTemplate = kafkaTemplate;
    }

    public void sendSessionEvent(SessionEvent event ) {
        KafkaTemplate.send(TOPIC, event.userId(), event);
    }
}
