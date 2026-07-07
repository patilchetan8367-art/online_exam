package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Exam;
import com.Service.ExamService;

@RestController
@RequestMapping("/exam")
@CrossOrigin("*")
public class ExamController {
	
	
	@Autowired
	ExamService exser;
	@PostMapping("/addexam")
	public Exam addexam(@RequestBody Exam exam)
	{
		return exser.saveExam(exam);
	}
	@GetMapping("/getallexams")
	public List<Exam> getallexams(){
		
		return exser.getallexams();
	}
	
	
	
	

}
