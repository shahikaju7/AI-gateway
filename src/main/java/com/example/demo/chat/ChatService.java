package com.example.demo.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatService {

    private final ChatClient client;

    public ChatService(ChatClient.Builder builder) {
        this.client = builder
                .defaultSystem("You are a concise, helpful assistant.")
                .build();
    }

    public String ask(String message) {
        return client.prompt().user(message).call().content();
    }

    public Flux<String> stream(String message) {
        return client.prompt().user(message).stream().content();
    }
}