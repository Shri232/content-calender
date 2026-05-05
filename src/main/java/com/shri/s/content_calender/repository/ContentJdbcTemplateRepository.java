package com.shri.s.content_calender.repository;

import com.shri.s.content_calender.model.Content;
import com.shri.s.content_calender.model.Status;
import com.shri.s.content_calender.model.Type;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class ContentJdbcTemplateRepository {

    private final JdbcTemplate jdbcTemplate;

    public ContentJdbcTemplateRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private static Content mapRow (ResultSet rs, int rowNo) throws SQLException{
        return new Content(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("desc"),
                Status.valueOf(rs.getString("status")),
                Type.valueOf(rs.getString("content_type")),
                rs.getObject("date_created", LocalDateTime.class),
                rs.getObject("date_updated", LocalDateTime.class),
                rs.getString("url")
        );
    }

    public List<Content> getAllcontetnt(){
        String sql = "SELECT * FROM Content";
        List<Content> contents = jdbcTemplate.query(sql, ContentJdbcTemplateRepository::mapRow);
        return contents;
    }

    public void createContent(String title, String desc, Status status, Type content_type, String url){
        String sql = "INSERT INTO Content (title, desc, status, content_type, date_created, url) VALUES (?,?,?,?,NOW(),?)";
        jdbcTemplate.update(sql,title,desc,status,content_type,url);
    }

    public void updateContent(int id, String title, String desc, Status status, Type content_type, String url){
        String sql = "UPDATE Content title = ?, desc = ?, status = ?, content_type = ?, date_updated = NOW(), url =? WHERE id = ?";
        jdbcTemplate.update(sql,id,title,desc,status,content_type,url);
    }

    public void deleteContent(int id){
        String sql = "DELETE FROM Content WHERE id = ?";
        jdbcTemplate.update(sql,id);
    }

    public Content getContent(int id){
        String sql = "SELECT * FROM Content WHERE id = ?";
        Content content = jdbcTemplate.queryForObject(sql, ContentJdbcTemplateRepository::mapRow);
        return content;
    }

}
