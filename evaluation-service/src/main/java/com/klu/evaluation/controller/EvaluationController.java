
package com.klu.evaluation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.evaluation.entity.Evaluation;
import com.klu.evaluation.service.EvaluationService;

@RestController
@RequestMapping("/evaluations")
public class EvaluationController {

    private final EvaluationService evaluationService;

    public EvaluationController(EvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    // Create evaluation
    @PostMapping("/evaluate/{studentId}/{examId}")
    public ResponseEntity<Evaluation> evaluate(
            @PathVariable Long studentId,
            @PathVariable Long examId) {

        Evaluation evaluation =
                evaluationService.evaluate(studentId, examId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(evaluation);
    }

    // Get all evaluations
    @GetMapping
    public ResponseEntity<List<Evaluation>> getAllEvaluations() {
        return ResponseEntity.ok(
                evaluationService.getAll()
        );
    }

    // Get evaluation by ID
    @GetMapping("/{id}")
    public ResponseEntity<Evaluation> getById(
            @PathVariable Long id) {

        Evaluation evaluation =
                evaluationService.getById(id);

        if (evaluation == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(evaluation);
    }

    // Get evaluations by student ID
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Evaluation>> getByStudent(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                evaluationService.getByStudent(studentId)
        );
    }

    // Get evaluations by exam ID
    @GetMapping("/exam/{examId}")
    public ResponseEntity<List<Evaluation>> getByExam(
            @PathVariable Long examId) {

        return ResponseEntity.ok(
                evaluationService.getByExam(examId)
        );
    }
}
