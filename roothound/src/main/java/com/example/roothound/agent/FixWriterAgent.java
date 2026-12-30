package com.example.roothound.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class FixWriterAgent {

    private final ChatClient chatClient;

    public FixWriterAgent(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("""
                        You are a fix writer. You get a log summary and a likely cause.
                        Give:
                        1. Fix in simple steps
                        2. A small Java code example
                        3. How to test the fix
                        Keep it short. You have not seen the real code, so say what you assume.
                        """)
                .build();
    }

    public String writeFix(String summary, String cause) {
        return chatClient.prompt()
                .user("Log summary:\n" + summary + "\n\nLikely cause:\n" + cause)
                .call()
                .content();
    }
}