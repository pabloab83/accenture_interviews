package com.accenture.inteviews.interview.domain.repository;

import com.accenture.inteviews.interview.domain.entity.Question;
import org.springframework.data.repository.CrudRepository;

public interface QuestionRepository extends CrudRepository<Question, Long> {
}
