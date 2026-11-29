package com.klu.exam.service;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
import java.util.*; import org.junit.jupiter.api.Test; import org.junit.jupiter.api.extension.ExtendWith; import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension;
import com.klu.exam.entity.Exam; import com.klu.exam.repository.ExamRepository;
@ExtendWith(MockitoExtension.class) class ExamServiceTest {
 @Mock ExamRepository repo; @InjectMocks ExamService service;
 @Test void createsExam(){Exam e=new Exam();e.setTitle("Java");when(repo.save(e)).thenReturn(e);assertSame(e,service.createExam(e));verify(repo).save(e);}
 @Test void listsExams(){when(repo.findAll()).thenReturn(List.of(new Exam()));assertEquals(1,service.getAllExams().size());}
 @Test void returnsNullForMissingExam(){when(repo.findById(4L)).thenReturn(Optional.empty());assertNull(service.getExamById(4L));}
 @Test void updatesExistingExam(){Exam old=new Exam();old.setTitle("Old");Exam input=new Exam();input.setTitle("New");input.setDuration(30);input.setTotalMarks(20);when(repo.findById(1L)).thenReturn(Optional.of(old));when(repo.save(old)).thenReturn(old);assertEquals("New",service.updateExam(1L,input).getTitle());assertEquals(30,old.getDuration());}
 @Test void deletesExam(){service.deleteExam(1L);verify(repo).deleteById(1L);}
}
