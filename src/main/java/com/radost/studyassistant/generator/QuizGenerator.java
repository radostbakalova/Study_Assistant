package com.radost.studyassistant.generator;

import com.radost.studyassistant.model.entity.GeneratedQuestion;

import java.util.List;

public interface QuizGenerator {
    List<GeneratedQuestion> generate(String topic, String content, Integer numberOfQuestions);
}
