package com.klu.evaluation.service;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
import java.util.*; import org.junit.jupiter.api.Test; import org.junit.jupiter.api.extension.ExtendWith; import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension;
import com.klu.evaluation.entity.Evaluation; import com.klu.evaluation.repository.EvaluationRepository;
@ExtendWith(MockitoExtension.class) class EvaluationServiceTest {
 @Mock EvaluationRepository repo;
 @Test void getsEvaluationById(){Evaluation e=new Evaluation();e.setEvaluationId(12L);EvaluationService service=new EvaluationService(repo,"test-internal-key");when(repo.findById(12L)).thenReturn(Optional.of(e));assertSame(e,service.getById(12L));}
 @Test void returnsNullForMissingEvaluation(){EvaluationService service=new EvaluationService(repo,"test-internal-key");when(repo.findById(99L)).thenReturn(Optional.empty());assertNull(service.getById(99L));}
 @Test void listsEvaluationsForStudent(){EvaluationService service=new EvaluationService(repo,"test-internal-key");service.getByStudent(3L);verify(repo).findByStudentId(3L);}
 @Test void listsAllEvaluations(){EvaluationService service=new EvaluationService(repo,"test-internal-key");service.getAll();verify(repo).findAll();}
}
