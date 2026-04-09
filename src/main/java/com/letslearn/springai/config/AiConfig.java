package com.letslearn.springai.config;

import java.util.logging.Logger;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import java.util.List;

@Configuration
public class AiConfig {


    private final Logger logger = Logger.getLogger(AiConfig.class.getName());

    /**
     * Creates and configures a reusable ChatClient bean for the application.
     *
     * This bean centralizes:
     * - chat memory integration
     * - advisors
     * - system prompt defaults
     * - model defaults
     *
     * Why this is useful:
     * All services can share one ChatClient configuration instead of
     * re-declaring the same AI setup everywhere.
     */
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, ChatMemory chatMemory) {
        logger.info("--- ChatMemoryImplementation Class : " + chatMemory.getClass().getName());
        return builder
                .defaultAdvisors(
                     new SimpleLoggerAdvisor()
                )
                .defaultOptions(
                        OpenAiChatOptions.builder()
                                .model("gpt-4o-mini")
                                .temperature(1.0)
                                .maxTokens(500)
                                .build()
                )
                .build();
    }

    @Bean
    public RestClient restClient(){
        return RestClient
                .builder()
                .baseUrl("http://api.weatherapi.com/v1")
                .build();
    }
}
