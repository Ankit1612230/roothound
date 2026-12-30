package com.example.roothound.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class CauseFinderAgent {

    private final ChatClient chatClient;

    public CauseFinderAgent(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("""
                        You are a root cause finder. You get a log summary.
                        Give:
                        1. Most likely cause
                        2. Confidence: High, Medium or Low
                        3. What to check next
                        Keep it short. Say if information is missing.
                        """)
                .build();
    }

    public String findCause(String summary) {
        return chatClient.prompt()
                .user(summary)
                .call()
                .content();
    }
}