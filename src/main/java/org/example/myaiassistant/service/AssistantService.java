package org.example.myaiassistant.service;

import org.example.myaiassistant.model.GeminiModel;
import org.example.myaiassistant.repository.repository;
import org.springframework.stereotype.Service;

@Service
public class AssistantService {
    private final repository repo;

    public AssistantService(repository repo) {
        this.repo = repo;
    }
    public GeminiModel create(GeminiModel model){
        return repo.save(model);

    }
}
