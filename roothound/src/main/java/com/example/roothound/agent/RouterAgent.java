package com.example.roothound.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class RouterAgent {

    public enum Category {
        DATABASE("Check connections, queries, schema and transactions."),
        NETWORK("Check timeouts, URLs, ports and whether the other service is up."),
        CODE("Check null values, wrong inputs and logic errors.");

        public final String hint;

        Category(String hint) {
            this.hint = hint;
        }
    }

    public record Route(Category category) {}

    private final ChatClient chatClient;

    public RouterAgent(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("Classify the log summary as DATABASE, NETWORK or CODE.")
                .build();
    }

    public Category route(String summary) {
        return chatClient.prompt()
                .user(summary)
                .call()
                .entity(Route.class)
                .category();
    }
}