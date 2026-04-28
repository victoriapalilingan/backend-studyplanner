package com.studyplanner.studyplanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.studyplanner.studyplanner")
public class StudyplannerApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudyplannerApplication.class, args);
    }
}