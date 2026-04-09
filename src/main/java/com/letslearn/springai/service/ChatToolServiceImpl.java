package com.letslearn.springai.service;

import com.letslearn.springai.tools.PersonalDetailsTool;
import com.letslearn.springai.tools.SimpleDateTimeTool;
import com.letslearn.springai.tools.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ChatToolServiceImpl implements ChatToolService{

    private ChatClient chatClient;
    private WeatherTool weatherTool;


    public ChatToolServiceImpl(ChatClient chatClient, WeatherTool weatherTool) {
        this.chatClient = chatClient;
        this.weatherTool = weatherTool;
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

    @Override
    public String chatForGetWeather(String query) {
        return chatClient
                .prompt()
                .tools(new SimpleDateTimeTool(), weatherTool)
                .user(query)
                .call()
                .content();
    }
}
