package com.klu.exam.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.klu.exam.entity.Question;
import com.klu.exam.repository.ExamRepository;
import com.klu.exam.repository.QuestionRepository;

@Service
@Transactional
public class QuestionService {
    private final QuestionRepository questionRepository;
    private final ExamRepository examRepository;

    public QuestionService(QuestionRepository questionRepository, ExamRepository examRepository) {
        this.questionRepository = questionRepository;
        this.examRepository = examRepository;
    }

    public Question create(Long examId, Question question) {
        requireExam(examId);
        question.setQuestionId(null);
        question.setExamId(examId);
        return questionRepository.save(question);
    }

    @Transactional(readOnly = true)
    public List<Question> findByExam(Long examId) {
        requireExam(examId);
        return questionRepository.findByExamId(examId);
    }

    @Transactional(readOnly = true)
    public Question findById(Long examId, Long questionId) {
        requireExam(examId);
        return questionRepository.findById(questionId)
                .filter(q -> examId.equals(q.getExamId())).orElse(null);
    }

    public Question update(Long examId, Long questionId, Question details) {
        Question existing = findById(examId, questionId);
        if (existing == null) return null;
        existing.setQuestionText(details.getQuestionText());
        existing.setOptionA(details.getOptionA());
        existing.setOptionB(details.getOptionB());
        existing.setOptionC(details.getOptionC());
        existing.setOptionD(details.getOptionD());
        existing.setCorrectAnswer(details.getCorrectAnswer());
        existing.setMarks(details.getMarks());
        return questionRepository.save(existing);
    }

    public boolean delete(Long examId, Long questionId) {
        Question existing = findById(examId, questionId);
        if (existing == null) return false;
        questionRepository.delete(existing);
        return true;
    }

    @Transactional(readOnly = true)
    public List<Question> findInternalByExam(Long examId) { return findByExam(examId); }

    private void requireExam(Long examId) {
        if (!examRepository.existsById(examId)) throw new IllegalArgumentException("Exam not found");
    }
}
