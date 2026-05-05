package com.shri.s.content_calender.controller;


import com.shri.s.content_calender.config.ContentCalendarProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    private final ContentCalendarProperties properties;

    HomeController(ContentCalendarProperties properties){
        this.properties = properties;
    }


    @GetMapping("/")
    public ContentCalendarProperties hello(){
        return properties;
    }
}
