package ru.kuznetsov.generator.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.kuznetsov.generator.dto.MessageDto;

@Service
@RequiredArgsConstructor
public class KafkaService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    Logger logger = LoggerFactory.getLogger(KafkaService.class);

    public void sendMessage(MessageDto message) {
        logger.info("Sending Message topic: {}, message: {}", message.getTopic(), message.getMessage());
        kafkaTemplate.send(message.getTopic(), message.getMessage());
    }
}
