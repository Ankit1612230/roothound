package com.example.roothound.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class LogReaderAgent {

    private final ChatClient chatClient;

    public LogReaderAgent(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("""
                        You are a log reader. From the log, list only:
                        1. Error type
                        2. Error message
                        3. Class and line number
                        Keep it short. Do not guess anything missing.
                        """)
                .build();
    }

    public String read(String log) {
        return chatClient.prompt()
                .user(log)
                .call()
                .content();
    }
}