package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Question;
import com.Service.QuestionService;

@RestController
@RequestMapping("/question")
@CrossOrigin("*")
public class QuestionController {
	
	@Autowired
	QuestionService qser;
	
	@PostMapping("/addquestion")
	public Question addQuestion(@RequestBody Question question)
	{
		return qser.saveQuestion(question);
	}
	
	@GetMapping("/exam")
	public List<Question> getQuestions(@RequestParam Integer examId)
	{
		return qser.getQuestionByExam(examId);
	}
	@DeleteMapping("/{id}")
	public String deleteQuestion(@PathVariable Integer id) {

	    qser.deleteQuestion(id);

	    return "Question Deleted Successfully";
	}
	@PutMapping("/{id}")
	public Question updateQuestion(
	        @PathVariable Integer id,
	        @RequestBody Question question) {

	    return qser.updateQuestion(id, question);
	}
	@GetMapping("/all")
	public List<Question> getAllQuestions() {
	    return qser.getAllQuestions();
	}
	
	

}
