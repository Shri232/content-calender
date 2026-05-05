package com.shri.s.content_calender.repository;

import com.shri.s.content_calender.model.Content;
import com.shri.s.content_calender.model.Status;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface ContentRepository extends ListCrudRepository<Content,Integer> {

    List<Content> findAllByTitleContains(String keyword);

    @Query("""
        SELECT * FROM Content 
        WHERE status = : status 
    """)
    List<Content> findAllByStatus(@Param("status") Status status);
}

