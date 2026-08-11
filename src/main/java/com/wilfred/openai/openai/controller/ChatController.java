package com.wilfred.openai.openai.controller;

import com.wilfred.openai.openai.advisors.TokenUsageAdvisors;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/api")
public class ChatController {
    private final ChatClient chatClient;

    public ChatController(@Qualifier("ollamaChatClient")ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam("message") String message) {
        return chatClient.prompt(message)
                .advisors(List.of(new SimpleLoggerAdvisor(), new TokenUsageAdvisors()))
                .call().content();
    }
}
