package com.klu.exam.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.klu.exam.entity.Question;
import com.klu.exam.repository.ExamRepository;
import com.klu.exam.repository.QuestionRepository;

@ExtendWith(MockitoExtension.class)
class QuestionServiceTest {
    @Mock QuestionRepository questionRepository;
    @Mock ExamRepository examRepository;
    @InjectMocks QuestionService questionService;

    @Test void createAssignsExamAndSavesQuestion() {
        Question q = new Question(); q.setQuestionText("Java?");
        when(examRepository.existsById(10L)).thenReturn(true);
        when(questionRepository.save(any(Question.class))).thenAnswer(i -> i.getArgument(0));
        Question saved = questionService.create(10L, q);
        assertEquals(10L, saved.getExamId());
        verify(questionRepository).save(q);
    }

    @Test void createRejectsUnknownExam() {
        when(examRepository.existsById(99L)).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> questionService.create(99L, new Question()));
        verifyNoInteractions(questionRepository);
    }

    @Test void findsQuestionOnlyInsideRequestedExam() {
        when(examRepository.existsById(10L)).thenReturn(true);
        when(examRepository.existsById(11L)).thenReturn(true);
        Question q = new Question(); q.setQuestionId(5L); q.setExamId(10L);
        when(questionRepository.findById(5L)).thenReturn(Optional.of(q));
        assertSame(q, questionService.findById(10L, 5L));
        assertNull(questionService.findById(11L, 5L));
    }

    @Test void updatesQuestionFields() {
        when(examRepository.existsById(10L)).thenReturn(true);
        Question existing = new Question(); existing.setQuestionId(5L); existing.setExamId(10L);
        when(questionRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(questionRepository.save(existing)).thenReturn(existing);
        Question input = new Question(); input.setQuestionText("Updated?"); input.setOptionA("A"); input.setMarks(3);
        Question updated = questionService.update(10L, 5L, input);
        assertEquals("Updated?", updated.getQuestionText());
        assertEquals("A", updated.getOptionA());
        assertEquals(3, updated.getMarks());
    }

    @Test void deletesExistingQuestion() {
        when(examRepository.existsById(10L)).thenReturn(true);
        Question existing = new Question(); existing.setQuestionId(5L); existing.setExamId(10L);
        when(questionRepository.findById(5L)).thenReturn(Optional.of(existing));
        assertTrue(questionService.delete(10L, 5L));
        verify(questionRepository).delete(existing);
    }
}
