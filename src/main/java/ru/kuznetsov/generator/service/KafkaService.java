package ru.kuznetsov.generator.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.kuznetsov.generator.dto.MessageDto;

import static ru.kuznetsov.generator.config.TopicNames.MESSAGE_TOPIC_NAME;

@Service
@RequiredArgsConstructor
public class KafkaService {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final KafkaTemplate<String, String> kafkaTemplate;

    Logger logger = LoggerFactory.getLogger(KafkaService.class);

    public void sendMessage(MessageDto message) {
        logger.info("Sending Message author: {}, message: {}", message.getAuthor(), message.getMessage());
        try {
            String value = objectMapper.writeValueAsString(message);
            kafkaTemplate.send(MESSAGE_TOPIC_NAME, value);
        } catch (JsonProcessingException e) {
            logger.error("error during sending of the message: {}", message);
            logger.error(e.getMessage());
        }
    }
}
