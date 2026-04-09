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

/*    @Autowired
    private ChatAdvancedRAGService chatAdvancedRAGService;*/

    @Autowired
    private ChatToolService chatToolService;

/*    @Autowired
    private DataLoaderImpl dataLoader;*/

    public ChatToolsController(ChatToolService chatToolService) {
        this.chatToolService = chatToolService;
    }

   /* @GetMapping("/load-data")
    public ResponseEntity<String> loadDataToVectorDb(){
        this.chatAdvancedRAGService.saveData(Helper.getData());
        return ResponseEntity.ok("Loaded");
    }

    @GetMapping("/chat")
    public ResponseEntity<String> getResponse(
            @RequestParam(name="query") String query)
    {
        return ResponseEntity.ok(chatAdvancedRAGService.getResponse(query));
    }


    @GetMapping("/json")
    public ResponseEntity<?> loadDataFromJson(
            @RequestParam(name="query") String query)
    {
        return ResponseEntity.ok(dataLoader.loadDocumentsFromJson());
    }

    @GetMapping("/pdf")
    public ResponseEntity<?> loadDataFromPdf(
            @RequestParam(name="query") String query)
    {
        return ResponseEntity.ok(dataLoader.loadDocumentsFromPdf());
    }*/

    @GetMapping("/tools")
    public ResponseEntity<String> getResponseUsingTools(
            @RequestParam(name="query") String query)
    {
        return ResponseEntity.ok(chatToolService.chat(query));
    }

}
