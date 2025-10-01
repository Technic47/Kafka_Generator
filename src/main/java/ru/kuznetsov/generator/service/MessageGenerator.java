package ru.kuznetsov.generator.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.kuznetsov.generator.dto.MessageDto;

import java.time.LocalDateTime;


@Service
public class MessageGenerator {

    @Value("${spring.kafka.groupId}")
    private String author;

    public MessageDto generateMessage() {
        MessageDto messageDto = new MessageDto();
        messageDto.setAuthor(author);
        messageDto.setMessage("Generated message " + LocalDateTime.now());

        return messageDto;
    }
}
