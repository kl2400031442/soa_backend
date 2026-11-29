package com.klu.exam.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.exam.entity.Exam;
import com.klu.exam.repository.ExamRepository;

@Service
public class ExamService {

    private final ExamRepository examRepository;

    public ExamService(ExamRepository examRepository) {
        this.examRepository = examRepository;
    }

    public Exam createExam(Exam exam) {
        return examRepository.save(exam);
    }

    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    public Exam getExamById(Long id) {
        return examRepository.findById(id).orElse(null);
    }

    public Exam updateExam(Long id, Exam examDetails) {

        Exam existingExam = examRepository.findById(id).orElse(null);

        if (existingExam != null) {
            existingExam.setTitle(examDetails.getTitle());
            existingExam.setDuration(examDetails.getDuration());
            existingExam.setTotalMarks(examDetails.getTotalMarks());

            return examRepository.save(existingExam);
        }

        return null;
    }

    public void deleteExam(Long id) {
        examRepository.deleteById(id);
    }
}