package com.example.studybuddy;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AskController {

    private final ChatClient chatClient;

    public AskController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @PostMapping("/ask")
    public String ask(@RequestBody String question) {
        return chatClient.prompt()
                .system("""
                		+ "        You are a study helper for Java, DBMS and programming.\r\n"
                		+ "        If the question is about anything else, politely say you only help with studies.\r\n"
                		+ "        Answer in simple words, in plain text without markdown symbols.\r\n"
                		+ "        """)
                .user(question)
                .call()
                .content();
    }
}