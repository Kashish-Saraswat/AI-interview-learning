package com.ai.interview.services.serviceImpl;

import com.ai.interview.AIService.AIService;
import com.ai.interview.dto.InterviewRequest;
import com.ai.interview.dto.InterviewResponse;
import com.ai.interview.entity.InterviewSession;
import com.ai.interview.entity.Question;
import com.ai.interview.repository.InterviewSessionRepository;
import com.ai.interview.repository.QuestionRepository;
import com.ai.interview.services.service.InterviewService;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InterviewServiceImpl implements InterviewService {
    private final InterviewSessionRepository sessionRepo;
    private final AIService aiService;
    private final QuestionRepository questionRepo;
    @Override
    public InterviewResponse startInterview(InterviewRequest request) {
            InterviewSession session = new InterviewSession();
            session.setRole(request.role());
            session.setDifficulty(request.difficulty());
            session.setStatus("STARTED");

            session = sessionRepo.save(session);

            String questionText = aiService.generateQuestion(
                    request.role(),
                    request.difficulty()
            );
            Question question = new Question();
            question.setSessionId(session.getId());
            question.setQuestionText(questionText);
            question.setSequenceNo(1);

            questionRepo.save(question);
            return new InterviewResponse(session.getId(), questionText);
        }
    }

