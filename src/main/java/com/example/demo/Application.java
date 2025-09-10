package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(StudentRepository studentRepository) {
        return args -> {
            Student anoop = new Student("Anoop","Giani","anoop.giani@td.com",43);
            studentRepository.save(anoop);
            Student anjali = new Student("Anjali","Das","anjali.das@td.com",47);
            studentRepository.save(anjali);
            Student anand = new Student("Anand","Giani","anand.giani@td.com",39);
            studentRepository.save(anand);
            studentRepository.delete(anoop);
            studentRepository.deleteById(Long.valueOf(2));
        };

    }
}
