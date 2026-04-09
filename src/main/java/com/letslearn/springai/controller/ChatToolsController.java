package com.letslearn.springai.controller;

//import com.letslearn.springai.helper.Helper;
//import com.letslearn.springai.service.ChatAdvancedRAGService;
import com.letslearn.springai.service.ChatToolService;
//import com.letslearn.springai.service.DataLoaderImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/advanced-rag")
public class ChatToolsController {



    @Autowired
    private ChatToolService chatToolService;

    public ChatToolsController(ChatToolService chatToolService) {
        this.chatToolService = chatToolService;
    }

    @GetMapping("/tools")
    public ResponseEntity<String> getResponseUsingTools(
            @RequestParam(name="query") String query)
    {
        return ResponseEntity.ok(chatToolService.chat(query));
    }

    @GetMapping("/weather")
    public ResponseEntity<String> getWeather(@RequestParam(name="query") String query){
        return ResponseEntity.ok(chatToolService.chatForGetWeather(query));
    }

}
