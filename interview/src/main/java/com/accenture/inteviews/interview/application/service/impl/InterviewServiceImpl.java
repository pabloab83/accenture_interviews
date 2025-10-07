package com.accenture.inteviews.interview.application.service.impl;


import com.accenture.inteviews.interview.infraestructure.in.dto.RequestDTO;
import com.accenture.inteviews.interview.infraestructure.out.dto.QuestionDTO;
import com.accenture.inteviews.interview.domain.entity.Question;
import com.accenture.inteviews.interview.domain.repository.QuestionRepository;
import com.accenture.inteviews.interview.application.service.InterviewService;
import com.accenture.inteviews.interview.infraestructure.out.service.OpenAIService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InterviewServiceImpl implements InterviewService {

    private final QuestionRepository questionRepository;
    private final OpenAIService openAIService;

    public InterviewServiceImpl(QuestionRepository questionRepository,
                                OpenAIService openAIService) {
        this.questionRepository = questionRepository;
        this.openAIService = openAIService;
    }

    @Override
    public List<QuestionDTO> getAll() {
        List<QuestionDTO> list= new ArrayList<>();
        this.questionRepository.findAll().forEach(question -> list.add(QuestionDTO.builder().id(question.getId()).description(question.getDescription()).build()));
        return list;
    }

    @Override
    public String evaluateQuestion(RequestDTO requestDTO) {
        Question question = this.questionRepository.findById(requestDTO.getQuestionID()).get();
        return  this.openAIService.getAnswer(question.getDescription(), requestDTO.getAnswerInterviewee());
    }


}
