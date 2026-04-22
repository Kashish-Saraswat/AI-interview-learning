package com.ai.interview.AIService;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    public String generateQuestion(String role, String difficulty) {
        return "What is dependency injection?";
    }
}