package com.klu.exam.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.exam.dto.QuestionResponse;
import com.klu.exam.entity.Exam;
import com.klu.exam.entity.Question;
import com.klu.exam.service.ExamService;
import com.klu.exam.service.QuestionService;

@RestController
@RequestMapping("/exams")
public class ExamController {
    private final ExamService examService;
    private final QuestionService questionService;

    public ExamController(ExamService examService, QuestionService questionService) {
        this.examService = examService;
        this.questionService = questionService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Exam> create(@RequestBody Exam exam) {
        return ResponseEntity.status(HttpStatus.CREATED).body(examService.createExam(exam));
    }

    @GetMapping
    public List<Exam> all() { return examService.getAllExams(); }

    @GetMapping("/{id}")
    public ResponseEntity<Exam> byId(@PathVariable Long id) {
        Exam exam = examService.getExamById(id);
        return exam == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(exam);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Exam> update(@PathVariable Long id, @RequestBody Exam exam) {
        Exam updated = examService.updateExam(id, exam);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (examService.getExamById(id) == null) return ResponseEntity.notFound().build();
        examService.deleteExam(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{examId}/questions")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Question> addQuestion(@PathVariable Long examId, @RequestBody Question question) {
        return ResponseEntity.status(HttpStatus.CREATED).body(questionService.create(examId, question));
    }

    @GetMapping("/{examId}/questions")
    public List<QuestionResponse> questions(@PathVariable Long examId) {
        return questionService.findByExam(examId).stream().map(QuestionResponse::from).toList();
    }

    @GetMapping("/{examId}/questions/{questionId}")
    public ResponseEntity<QuestionResponse> questionById(@PathVariable Long examId, @PathVariable Long questionId) {
        Question question = questionService.findById(examId, questionId);
        return question == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(QuestionResponse.from(question));
    }

    @PutMapping("/{examId}/questions/{questionId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Question> updateQuestion(@PathVariable Long examId, @PathVariable Long questionId,
            @RequestBody Question details) {
        Question updated = questionService.update(examId, questionId, details);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{examId}/questions/{questionId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long examId, @PathVariable Long questionId) {
        return questionService.delete(examId, questionId)
                ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
