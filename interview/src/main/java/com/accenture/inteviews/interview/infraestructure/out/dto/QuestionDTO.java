package com.accenture.inteviews.interview.infraestructure.out.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder // Enables the builder pattern for easy object creation
public class QuestionDTO {
    private Long id;
    private String description;
}
