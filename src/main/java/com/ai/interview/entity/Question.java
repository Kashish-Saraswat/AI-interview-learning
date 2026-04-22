package com.ai.interview.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="question")
@Data
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long sessionId;

    @Column(columnDefinition = "TEXT")
    private String questionText;

    private Integer sequenceNo;
}
