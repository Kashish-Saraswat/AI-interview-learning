package com.ai.interview.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="answer")
@Data
public class Answer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(columnDefinition = "TEXT")
    private String answerText;
    private Long questionId;

    private Double score;

    @Column(columnDefinition = "TEXT")
    private String feedback;
}
