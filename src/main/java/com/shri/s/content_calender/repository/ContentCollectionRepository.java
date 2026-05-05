package com.shri.s.content_calender.repository;

import com.shri.s.content_calender.model.Content;
import com.shri.s.content_calender.model.Status;
import com.shri.s.content_calender.model.Type;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ContentCollectionRepository {

    private final List<Content> ContentList = new ArrayList<>();

    public ContentCollectionRepository(){
    }

    public List<Content> findAll(Status status){

        if(status == null){
            return ContentList;
        }

        else{
            return ContentList.stream().filter(c -> c.status().equals(Status.PUBLISHED)).toList();

        }

    }

    public Optional<Content> findById(Integer id){
        return ContentList.stream().filter(c -> c.id().equals(id)).findFirst();
    }

    public void save(Content content){
        ContentList.add(content);
    }

    public void update(Content content, Integer id){
        ContentList.replaceAll(c -> c.id().equals(id) ? content : c);
    }

    public boolean existById(Integer id){
        return ContentList.stream().anyMatch(c -> c.id().equals(id));
    }

    public void delete(Integer id){
        ContentList.removeIf(c -> c.id().equals(id));
    }

    @PostConstruct
    public void init(){
        Content content = new Content(
                1,
                "My First Blog",
                "This is my first ever blog",
                Status.PUBLISHED,
                Type.ARTICLE,
                LocalDateTime.now(),
                null,
                ""
        );

        ContentList.add(content);
    }


}
