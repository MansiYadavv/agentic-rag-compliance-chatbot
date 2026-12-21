package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.ai.chat.client.ChatClient;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String getAnswer(String question) {

        return chatClient.prompt()
                .system("""
                    You are an enterprise compliance
                    and contract review assistant.

                    Analyze questions related to:
                    - NDA and MSA agreements
                    - Regulatory compliance
                    - Contractual obligations
                    - Data protection
                    - Liability and indemnification

                    Provide professional and structured answers.
                    Never invent contract clauses.
                    Ask for the document when necessary.
                    """)
                .user(question)
                .call()
                .content();
    }
}