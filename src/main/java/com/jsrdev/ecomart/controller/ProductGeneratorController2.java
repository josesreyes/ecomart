package com.jsrdev.ecomart.controller;

import com.jsrdev.ecomart.config.CounterTokens;
import com.knuddels.jtokkit.api.ModelType;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/generator2")
public class ProductGeneratorController2 {

    private final ChatClient chatClient;
    private final CounterTokens counterTokens;

    public ProductGeneratorController2(@Qualifier("gpt-4o") ChatClient chatClient, CounterTokens counterTokens) {
        this.chatClient = chatClient;
        this.counterTokens = counterTokens;
    }

    @GetMapping()
    String productGenerator() {
        var question = "Genera 5 productos ecológicos";

        var tokens = counterTokens(question, null);
        System.out.println("Counter Tokens: " + tokens);

        return this.chatClient.prompt()
                .user(question)
                .call()
                .content();
    }

    @GetMapping("/counter-tokens")
    public int counterTokens(String system, String user) {
        return counterTokens.counterTokens(system, user, ModelType.GPT_4O);
    }
}
