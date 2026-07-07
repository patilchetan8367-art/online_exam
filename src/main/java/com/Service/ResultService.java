package com.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.Question;
import com.Entity.Result;
import com.Repository.QuestionRepository;
import com.Repository.ResultRepository;
import com.dto.AnswerDto;
import com.dto.ExamSubmitDto;



@Service
public class ResultService {
	
	 @Autowired
	    private QuestionRepository questionRepo;

	    @Autowired
	    private ResultRepository resultRepo;

	    public Result submitExam(
	            ExamSubmitDto dto){
   
	        int score = 0;

	        for(AnswerDto answer : dto.getAnswers()){

	            Optional<Question> q =
	              questionRepo.findById(
	                    answer.getQuestionId());

	            if(q.isPresent()){

	                if(q.get()
	                     .getCorrectAnswer()
	                     .equalsIgnoreCase(
	                     answer.getSelectedAnswer())){

	                    score++;
	                }
	            }
	        }

	        Result result = new Result();

	        result.setStudentId(dto.getStudentId());

	        result.setExamId(dto.getExamId());
	        result.setScore(score);

	        double percentage =
	                (score * 100.0)
	                / dto.getAnswers().size();

	        result.setPercentage(percentage);

	        return resultRepo.save(result);
	    }
	        
	        public List<Result> getStudentResults(
	                Integer studentId){

	            return resultRepo.findByStudentId(
	                    studentId);
	            
	            
	    }
	}


