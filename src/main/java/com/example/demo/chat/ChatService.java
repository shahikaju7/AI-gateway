package com.example.demo.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ChatService {

    private final ChatClient client;
    private static final Logger logger = LoggerFactory.getLogger(ChatService.class);

    public ChatService(ChatClient.Builder builder) {
        this.client = builder
                .defaultSystem("You are a concise, helpful assistant.")
                .build();
    }

    public String ask(String message) {
    long start = System.currentTimeMillis();
    String answer = client.prompt().user(message).call().content();
    logger.info("chat_completed latencyMs={} promptChars={} answerChars={}",
            System.currentTimeMillis() - start, message.length(), answer.length());
    return answer;
}

    public Flux<String> stream(String message) {
        logger.info("Processing stream message: {}", message);
        return client.prompt().user(message).stream().content();
    }
}