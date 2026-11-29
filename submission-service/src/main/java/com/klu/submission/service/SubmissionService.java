package com.klu.submission.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import com.klu.submission.dto.SubmissionRequest;
import com.klu.submission.dto.SubmissionResult;
import com.klu.submission.entity.Submission;
import com.klu.submission.repository.SubmissionRepository;

@Service
public class SubmissionService {
 private final SubmissionRepository repo; private final RestClient client; private final String evaluationUrl;
 public SubmissionService(SubmissionRepository repo,@Value("${services.evaluation-url:http://localhost:8084}") String evaluationUrl){this.repo=repo;this.evaluationUrl=evaluationUrl;this.client=RestClient.builder().build();}
 public SubmissionResult submitAnswers(SubmissionRequest request){
  if(request.getStudentId()==null||request.getExamId()==null) throw new IllegalArgumentException("studentId and examId are required");
  Map<Long,String> answers=request.getAnswers();
  if(answers==null||answers.isEmpty()){if(request.getQuestionId()==null)throw new IllegalArgumentException("answers must contain at least one question");answers=Map.of(request.getQuestionId(),request.getSelectedAnswer()==null?"":request.getSelectedAnswer());}
  String time=LocalDateTime.now().toString(); List<Submission> saved=new ArrayList<>();
  for(var entry:answers.entrySet()){if(entry.getKey()==null)continue; Submission s=new Submission();s.setStudentId(request.getStudentId());s.setExamId(request.getExamId());s.setQuestionId(entry.getKey());s.setSelectedAnswer(entry.getValue());s.setSubmittedAt(time);s.setStatus("SUBMITTED");saved.add(repo.save(s));}
  if(saved.isEmpty())throw new IllegalArgumentException("No valid answers were supplied");
  Long evaluationId=tryEvaluate(request.getStudentId(),request.getExamId());
  if(evaluationId!=null)for(Submission s:saved){s.setEvaluationId(evaluationId);repo.save(s);}
  Submission first=saved.get(0);return new SubmissionResult(first.getSubmissionId(),first.getStudentId(),first.getExamId(),evaluationId,first.getStatus(),first.getSubmittedAt());
 }
 public SubmissionResult getById(Long id){Submission s=repo.findById(id).orElseThrow(()->new IllegalArgumentException("Submission not found: "+id));Long evaluationId=s.getEvaluationId();if(evaluationId==null){evaluationId=tryEvaluate(s.getStudentId(),s.getExamId());if(evaluationId!=null){s.setEvaluationId(evaluationId);repo.save(s);}}return new SubmissionResult(s.getSubmissionId(),s.getStudentId(),s.getExamId(),evaluationId,s.getStatus(),s.getSubmittedAt());}
 private Long tryEvaluate(Long studentId,Long examId){try{EvaluationResponse r=client.post().uri(evaluationUrl+"/evaluations/evaluate/{studentId}/{examId}",studentId,examId).retrieve().body(EvaluationResponse.class);return r==null?null:r.evaluationId();}catch(RuntimeException ex){return null;}}
 public List<Submission> getByStudent(Long id){return repo.findByStudentId(id);} public List<Submission> getByExam(Long id){return repo.findByExamId(id);} public List<Submission> getAll(){return repo.findAll();}
 public record EvaluationResponse(Long evaluationId){}
}
