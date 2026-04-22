package com.ai.interview.controller;

import com.ai.interview.dto.InterviewRequest;
import com.ai.interview.dto.InterviewResponse;
import com.ai.interview.services.service.InterviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("test/interview")
@RequiredArgsConstructor
public class InterviewController {
    private InterviewService interviewService;
    @PostMapping("/start")
    public InterviewResponse startInterview(@RequestBody InterviewRequest request) {
        return interviewService.startInterview(request);
    }
}
