package com.jsrdev.ecomart.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/generator2")
public class ProductGeneratorController2 {

    private final ChatClient chatClient;

    public ProductGeneratorController2(@Qualifier("gpt-4o") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping()
    String productGenerator() {
        var question = "Genera 5 productos ecológicos";
        return this.chatClient.prompt()
                .user(question)
                .call()
                .content();
    }
}
