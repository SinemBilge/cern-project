package com.todo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
@EnableJpaRepositories
@EntityScan
public class TodoApplication {

    public static void main(String[] args) {
        System.setProperty("user.timezone", "UTC");
        SpringApplication.run(TodoApplication.class, args);
    }
    
    @Bean
    CommandLineRunner seed(TodoRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                Todo a = new Todo(); a.setTask("Implement loading - frontend only"); a.setPriority(1);
                Todo b = new Todo(); b.setTask("Implement search - frontend only"); b.setPriority(2);
                Todo c = new Todo(); c.setTask("Implement delete on click - frontend only"); c.setPriority(1);
                repo.save(a); repo.save(b); repo.save(c);
            }
        };
    }
    
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:3000", "http://frontend")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
            }
        };
    }
}
