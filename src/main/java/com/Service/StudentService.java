package com.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.Student;
import com.Repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
    StudentRepository Repo;
	
	public Student Savestudent(Student student)
	{
		return Repo.save(student);
	}
	
	public Student LoginStudent(String email,String password)
	{
		return Repo.findByEmailAndPassword(email, password);
	}
}
