package com.klu.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.exam.entity.Question;
import com.klu.exam.service.QuestionService;

@RestController
@RequestMapping("/internal/exams")
public class InternalExamController {
    private final QuestionService questionService;
    private final String internalKey;

    public InternalExamController(QuestionService questionService,
            @Value("${security.internal-key}") String internalKey) {
        this.questionService = questionService;
        this.internalKey = internalKey;
    }

    @GetMapping("/{examId}/questions")
    public List<Question> questions(@PathVariable Long examId, @RequestHeader("X-Internal-Key") String key) {
        if (!internalKey.equals(key)) throw new IllegalArgumentException("Invalid internal key");
        return questionService.findInternalByExam(examId);
    }
}
