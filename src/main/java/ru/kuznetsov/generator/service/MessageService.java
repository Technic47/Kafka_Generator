package ru.kuznetsov.generator.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final KafkaService kafkaService;
    private final MessageGenerator messageGenerator;

    public long sendGeneratedMessages(long amount) {
        long count = 1;

        while (count <= amount) {
            kafkaService.sendMessage(messageGenerator.generateMessage());
            count ++;
        }

        return count - 1;
    }
}
