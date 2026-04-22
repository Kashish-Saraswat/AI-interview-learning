package com.ai.interview;

import org.springframework.boot.SpringApplication;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import org.springframework.boot.autoconfigure.SpringBootApplication;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@SpringBootApplication
public class InterviewApplication {
    public static void main(String[] args) {
        SpringApplication.run(InterviewApplication.class,args);
       System.out.println("The process of interview is initiated.");
    }
}
