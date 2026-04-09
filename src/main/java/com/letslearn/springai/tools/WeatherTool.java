package com.letslearn.springai.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class WeatherTool {

    private RestClient restClient;

    public WeatherTool(RestClient restClient) {
        this.restClient = restClient;
    }

    @Value("${app.weather.api-key}")
    private String weatherApiKep;

    @Tool(description = "Get the weather details of selected city")
    public String getWeather(@ToolParam (description = "City name for which we want to know the weather") String city){

        Logger logger = LoggerFactory.getLogger("Fetching details for city : "+city);

        Map<String, Object> response = restClient
                .get()
                .uri(
                        builder -> builder.path("/current.json")
                                .queryParam("key", weatherApiKep)
                                .queryParam("q", city)
                                .build()
                )
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {
                });

        return response.toString();

    }
}
