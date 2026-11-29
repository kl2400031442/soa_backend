
package com.klu.evaluation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.evaluation.entity.Evaluation;

@Repository
public interface EvaluationRepository
        extends JpaRepository<Evaluation, Long> {

    List<Evaluation> findByStudentId(Long studentId);

    List<Evaluation> findByExamId(Long examId);

    java.util.Optional<Evaluation> findFirstByStudentIdAndExamIdOrderByEvaluationIdDesc(Long studentId, Long examId);
}
