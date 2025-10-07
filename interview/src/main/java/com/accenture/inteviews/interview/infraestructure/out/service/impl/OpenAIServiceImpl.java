package com.accenture.inteviews.interview.infraestructure.out.service.impl;

import com.accenture.inteviews.interview.infraestructure.out.service.OpenAIService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
public class OpenAIServiceImpl implements OpenAIService {

    private ChatModel chatModel;


    @Value("classpath:/templates/interview-prompt-template.st")
    private Resource interviewPromptTemplate;


    public OpenAIServiceImpl(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @Override
    public String getAnswer(String question, String answerInterviewee) {
        PromptTemplate promptTemplate = new PromptTemplate(interviewPromptTemplate);
        Prompt prompt = promptTemplate.create(Map.of("question", question,
                "candidate_answer", String.join("\n", answerInterviewee)));

        ChatResponse response = chatModel.call(prompt);
        return response.getResult().getOutput().getContent();
    }
}
