package org.example.myaiassistant.controller;


import org.example.myaiassistant.model.GeminiModel;
import org.example.myaiassistant.service.AssistantService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ModelController {
    public ModelController(AssistantService service) {
        this.service = service;
    }

    private final AssistantService service;

    @PostMapping("/assistant")
    public GeminiModel addModel(@RequestBody GeminiModel model){

        return service.create(model);
    }



}
