package com.klu.submission.dto;
import java.util.Map;
public class SubmissionRequest {
 private Long studentId, examId, questionId; private String selectedAnswer; private Map<Long,String> answers;
 public Long getStudentId(){return studentId;} public void setStudentId(Long v){studentId=v;}
 public Long getExamId(){return examId;} public void setExamId(Long v){examId=v;}
 public Long getQuestionId(){return questionId;} public void setQuestionId(Long v){questionId=v;}
 public String getSelectedAnswer(){return selectedAnswer;} public void setSelectedAnswer(String v){selectedAnswer=v;}
 public Map<Long,String> getAnswers(){return answers;} public void setAnswers(Map<Long,String> v){answers=v;}
}
