package com.jsrdev.ecomart.controller;

import com.jsrdev.ecomart.config.CounterTokens;
import com.knuddels.jtokkit.api.ModelType;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.ChatOptionsBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/categorization2")
public class ProductCategorizationController2 {

    private final ChatClient chatClient;
    private final CounterTokens counterTokens;

    public ProductCategorizationController2(@Qualifier("gpt-4o-mini") ChatClient chatClient, CounterTokens counterTokens) {
        this.chatClient = chatClient;
        this.counterTokens = counterTokens;
    }

    @GetMapping()
    String productCategorization(String product) {
        //var product = "Genera 5 productos ecológicos";
        var system = """
                        Actúa como un categorizador de productos y debes responder solo el nombre de la categoría del producto informado
                
                        Escoge una categoría de la siguiente lista:
                
                        1. Higiene Personal
                        2. Electrónicos
                        3. Deportes
                        4 Otros
                
                        Ejemplo de uso:
                
                        Producto: Pelota de fútbol
                        Respuesta: Deportes
                """;

        var tokens = counterTokens(system, product);
        System.out.println("Counter Tokens: " + tokens);

        return this.chatClient.prompt()
                .system(system)
                .user(product)
                .options(ChatOptionsBuilder.builder()
                        .withTemperature(0.82)
                        .build()
                )
                .advisors(new SimpleLoggerAdvisor())
                .call()
                .content();
    }

    public int counterTokens(String system, String user) {
        return counterTokens.counterTokens(system, user, ModelType.GPT_4O_MINI);
    }
}
