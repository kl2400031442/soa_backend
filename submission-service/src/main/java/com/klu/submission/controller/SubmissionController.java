package com.klu.submission.controller;
import java.util.List;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;
import com.klu.submission.dto.*;import com.klu.submission.entity.Submission;import com.klu.submission.service.SubmissionService;
@RestController @RequestMapping("/submissions")
public class SubmissionController {
 private final SubmissionService service; public SubmissionController(SubmissionService service){this.service=service;}
 @PostMapping public ResponseEntity<SubmissionResult> submitAnswer(@RequestBody SubmissionRequest request){return ResponseEntity.status(HttpStatus.CREATED).body(service.submitAnswers(request));}
 @GetMapping("/{id}") public SubmissionResult getById(@PathVariable Long id){return service.getById(id);}
 @GetMapping("/student/{studentId}") public List<Submission> getByStudent(@PathVariable Long studentId){return service.getByStudent(studentId);}
 @GetMapping("/exam/{examId}") public List<Submission> getByExam(@PathVariable Long examId){return service.getByExam(examId);}
 @GetMapping public List<Submission> getAll(){return service.getAll();}
}
