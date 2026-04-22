package com.ai.interview.services.service;

import com.ai.interview.dto.InterviewRequest;
import com.ai.interview.dto.InterviewResponse;

public interface InterviewService {
    InterviewResponse startInterview(InterviewRequest request);
}
