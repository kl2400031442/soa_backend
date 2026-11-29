package com.klu.evaluation.service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import com.klu.evaluation.entity.Evaluation;
import com.klu.evaluation.repository.EvaluationRepository;

@Service
public class EvaluationService {
 private final EvaluationRepository repo; private final RestClient client; private final String internalKey;
 public EvaluationService(EvaluationRepository repo,@Value("${security.internal-key}") String internalKey){this.repo=repo;this.internalKey=internalKey;this.client=RestClient.builder().build();}
 public Evaluation evaluate(Long studentId,Long examId){
  Evaluation result=repo.findFirstByStudentIdAndExamIdOrderByEvaluationIdDesc(studentId,examId).orElseGet(Evaluation::new);
  SubmissionResponse[] submissions=client.get().uri("http://localhost:8083/submissions/student/{studentId}",studentId).retrieve().body(SubmissionResponse[].class);
  if(submissions==null)submissions=new SubmissionResponse[0];
  final SubmissionResponse[] studentExamSubmissions=Arrays.stream(submissions).filter(s->examId.equals(s.examId())).toArray(SubmissionResponse[]::new);
  QuestionResponse[] questions=client.get().uri("http://localhost:8082/internal/exams/{examId}/questions",examId).header("X-Internal-Key",internalKey).retrieve().body(QuestionResponse[].class);
  if(questions==null)questions=new QuestionResponse[0];
  int correct=0,score=0;
  for(SubmissionResponse submission:studentExamSubmissions){for(QuestionResponse question:questions){if(submission.questionId()!=null&&submission.questionId().equals(question.questionId())&&submission.selectedAnswer()!=null&&question.correctAnswer()!=null&&submission.selectedAnswer().trim().equalsIgnoreCase(question.correctAnswer().trim())){correct++;score+=question.marks()==null?0:question.marks();break;}}}
  result.setStudentId(studentId);result.setExamId(examId);result.setTotalQuestions(questions.length);result.setCorrectAnswers(correct);result.setScore(score);result.setSubmissionId(studentExamSubmissions.length==0?null:studentExamSubmissions[0].submissionId());result.setResultStatus("EVALUATED");result.setEvaluatedAt(LocalDateTime.now());return repo.save(result);
 }
 public Evaluation getById(Long id){return repo.findById(id).orElse(null);} public List<Evaluation> getAll(){return repo.findAll();} public List<Evaluation> getByStudent(Long id){return repo.findByStudentId(id);} public List<Evaluation> getByExam(Long id){return repo.findByExamId(id);}
 public record SubmissionResponse(Long submissionId,Long studentId,Long examId,Long questionId,String selectedAnswer,String submittedAt,String status){}
 public record QuestionResponse(Long questionId,Long examId,String questionText,String optionA,String optionB,String optionC,String optionD,String correctAnswer,Integer marks){}
}
