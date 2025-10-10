package login_producer.service;

import login_producer.model.SessionEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static java.lang.System.*;

@Service
public class KafkaProducerService {
    private static final String TOPIC = "session-events";
    private final KafkaTemplate<String, SessionEvent> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, SessionEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendSessionEvent(SessionEvent event) {
        try {
            kafkaTemplate.send(TOPIC, event.userId(), event);
        } catch (Exception e) {
            err.println("Error sending Kafka event: " + e.getMessage());
        }

     }
    }

