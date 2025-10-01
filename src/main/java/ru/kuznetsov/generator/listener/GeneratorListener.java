package ru.kuznetsov.generator.listener;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.kuznetsov.generator.service.MessageService;

import static ru.kuznetsov.generator.config.TopicNames.GENERATOR_TOPIC_NAME;

@Component
@RequiredArgsConstructor
public class GeneratorListener {

    private final MessageService messageService;

    Logger logger = LoggerFactory.getLogger(GeneratorListener.class);

    @KafkaListener(topics = GENERATOR_TOPIC_NAME, groupId = "${spring.kafka.groupId}")
    public void listenGroupGenerator(String amount) {
        logger.info("Received amount for generation: {}", amount);

        messageService.sendGeneratedMessages(Long.parseLong(amount));

        logger.info("Generation completed");
    }
}
