package com.accenture.inteviews.interview.infraestructure.in.controller;


import com.accenture.inteviews.interview.infraestructure.in.dto.RequestDTO;
import com.accenture.inteviews.interview.infraestructure.out.dto.QuestionDTO;
import com.accenture.inteviews.interview.application.service.InterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interview")
public class InterviewController {
    private final InterviewService interviewService;

    @Autowired
    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @GetMapping("/list")
    public List<QuestionDTO> getallQuestions(){
        return this.interviewService.getAll();
    }

    @PostMapping("/answerInterviewee")
    public String getAnswer(@RequestBody RequestDTO requestDTO){
      return this.interviewService.evaluateQuestion(requestDTO);
    }
}
