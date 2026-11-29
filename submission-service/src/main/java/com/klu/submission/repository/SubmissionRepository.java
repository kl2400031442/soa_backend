package com.klu.submission.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.submission.entity.Submission;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    List<Submission> findByStudentId(Long studentId);

    List<Submission> findByExamId(Long examId);

    java.util.Optional<Submission> findBySubmissionId(Long submissionId);
}