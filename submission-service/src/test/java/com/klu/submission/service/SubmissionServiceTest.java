package com.klu.submission.service;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.ArgumentMatchers.*; import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test; import org.junit.jupiter.api.extension.ExtendWith; import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension;
import com.klu.submission.dto.SubmissionRequest; import com.klu.submission.entity.Submission; import com.klu.submission.repository.SubmissionRepository;
@ExtendWith(MockitoExtension.class) class SubmissionServiceTest {
 @Mock SubmissionRepository repo;
 @Test void savesSingleAnswerWhenEvaluationServiceUnavailable(){SubmissionService service=new SubmissionService(repo,"http://127.0.0.1:1");SubmissionRequest r=new SubmissionRequest();r.setStudentId(2L);r.setExamId(3L);r.setQuestionId(4L);r.setSelectedAnswer("B");when(repo.save(any(Submission.class))).thenAnswer(i->{Submission s=i.getArgument(0);s.setSubmissionId(9L);return s;});var result=service.submitAnswers(r);assertEquals(9L,result.submissionId());verify(repo,atLeastOnce()).save(argThat(s->s.getStudentId().equals(2L)&&s.getQuestionId().equals(4L)&&"B".equals(s.getSelectedAnswer())));}
 @Test void rejectsRequestWithoutStudentOrExam(){SubmissionService service=new SubmissionService(repo,"http://127.0.0.1:1");SubmissionRequest r=new SubmissionRequest();assertThrows(IllegalArgumentException.class,()->service.submitAnswers(r));verifyNoInteractions(repo);}
 @Test void listsByStudent(){SubmissionService service=new SubmissionService(repo,"http://127.0.0.1:1");service.getByStudent(5L);verify(repo).findByStudentId(5L);}
}
