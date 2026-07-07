package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.Exam;
import com.Repository.ExamRepository;

@Service
public class ExamService {
	
	@Autowired
	ExamRepository repo;
	
	
	public Exam saveExam(Exam exam)
	{
		return repo.save(exam);
	}
	
	public List<Exam> getallexams(){
		return repo.findAll();
		
	}

}
