package ru.kuznetsov.generator.service;

import org.springframework.stereotype.Service;
import ru.kuznetsov.generator.dto.MessageDto;

import java.time.LocalDateTime;
import java.util.List;

import static ru.kuznetsov.generator.config.TopicNames.MESSAGE_TOPIC_NAME;


@Service
public class MessageGenerator {

    private final List<String> topics = List.of(MESSAGE_TOPIC_NAME);

    public MessageDto generateMessage() {
        MessageDto messageDto = new MessageDto();
        messageDto.setTopic(topics.get(0));
        messageDto.setMessage("Generated message " + LocalDateTime.now());

        return messageDto;
    }
}
