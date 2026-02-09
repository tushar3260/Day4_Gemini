package org.example.myaiassistant.repository;

import org.example.myaiassistant.model.GeminiModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface repository extends MongoRepository<GeminiModel,String> {

}
