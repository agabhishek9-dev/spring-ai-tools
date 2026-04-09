package com.letslearn.springai.service;

import com.letslearn.springai.tools.PersonalDetailsTool;
import com.letslearn.springai.tools.SimpleDateTimeTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatToolServiceImpl implements ChatToolService{

    private ChatClient chatClient;

    public ChatToolServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public String chat(String query) {
        return chatClient
                .prompt()
                .tools(new SimpleDateTimeTool(), new PersonalDetailsTool())
                .user(query)
                .call()
                .content();
    }
}
