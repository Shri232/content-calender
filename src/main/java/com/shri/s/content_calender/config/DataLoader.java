package com.shri.s.content_calender.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.shri.s.content_calender.model.Content;
import com.shri.s.content_calender.repository.ContentRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ContentRepository repository;
    private final ObjectMapper objectMapper;

    DataLoader(ContentRepository repository, ObjectMapper objectMapper){
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception{
       try(InputStream inputStream = TypeReference.class.getResourceAsStream("/data/content.json")){
           repository.saveAll(objectMapper.readValue(inputStream,new TypeReference<List<Content>>(){}));
       }
    }
}
