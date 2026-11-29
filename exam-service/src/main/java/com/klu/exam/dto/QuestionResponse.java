package com.klu.exam.dto;

import com.klu.exam.entity.Question;

public record QuestionResponse(Long questionId, Long examId, String questionText, String optionA,
        String optionB, String optionC, String optionD, Integer marks) {
    public static QuestionResponse from(Question question) {
        return new QuestionResponse(question.getQuestionId(), question.getExamId(), question.getQuestionText(),
                question.getOptionA(), question.getOptionB(), question.getOptionC(), question.getOptionD(),
                question.getMarks());
    }
}
