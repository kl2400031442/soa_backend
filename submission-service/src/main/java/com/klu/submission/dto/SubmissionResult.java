package com.klu.submission.dto;
public record SubmissionResult(Long submissionId, Long studentId, Long examId, Long evaluationId, String status, String submittedAt) { }
