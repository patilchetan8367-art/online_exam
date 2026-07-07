package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Student;
import com.Service.StudentService;
import com.dto.loginRequest;
@CrossOrigin("*")
@RestController
@RequestMapping("/student")

public class StudentController {
	
	@Autowired
	
	StudentService studserv;
	@PostMapping("/Register")
	public Student ResisterStudent(@RequestBody Student student)
	{
		return studserv.Savestudent(student);
	}
	@PostMapping("/login")
	public ResponseEntity<?> login(
	        @RequestBody loginRequest request){

	    System.out.println(request.getEmail());
	    System.out.println(request.getPassword());

	    Student student =
	        studserv.LoginStudent(
	            request.getEmail(),
	            request.getPassword());

	    System.out.println(student);

	    if(student == null){
	        return ResponseEntity
	                .badRequest()
	                .body("Invalid Credentials");
	    }

	    return ResponseEntity.ok(student);
	}
}
