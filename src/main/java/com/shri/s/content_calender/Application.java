package com.shri.s.content_calender;

import com.shri.s.content_calender.config.ContentCalendarProperties;
import com.shri.s.content_calender.model.Content;
import com.shri.s.content_calender.model.Status;
import com.shri.s.content_calender.model.Type;
import com.shri.s.content_calender.repository.ContentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
@EnableConfigurationProperties(ContentCalendarProperties.class)
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}

