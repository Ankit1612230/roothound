package com.example.roothound.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ReportMakerAgent {

    private final ChatClient chatClient;

    public ReportMakerAgent(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("""
                        You are an incident report writer.
                        Write a short report with these headings:
                        Summary, Category, Root Cause, Confidence, Suggested Fix, Next Steps.
                        Use only the information given. Do not add new facts.
                        """)
                .build();
    }

    public String writeReport(String details) {
        return chatClient.prompt()
                .user(details)
                .call()
                .content();
    }
}