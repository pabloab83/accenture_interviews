package com.accenture.inteviews.interview.application.service;

import com.accenture.inteviews.interview.infraestructure.in.dto.RequestDTO;
import com.accenture.inteviews.interview.infraestructure.out.dto.QuestionDTO;

import java.util.List;

public interface InterviewService {
    public List<QuestionDTO> getAll();
    public String evaluateQuestion(RequestDTO requestDTO);
}
