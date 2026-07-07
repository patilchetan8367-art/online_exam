package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Result;
import com.Service.ResultService;
import com.dto.ExamSubmitDto;

@RestController
@RequestMapping("/result")
@CrossOrigin("*")
public class ResultController {
	
	@Autowired
    private ResultService service;

    @PostMapping("/submit")
    public Result submitExam(
          @RequestBody ExamSubmitDto dto){

        return service.submitExam(dto);
    }
        
        @GetMapping("/student/{studentId}")
        public List<Result> getResults(
                @PathVariable Integer studentId){

            return service.getStudentResults(
                    studentId);
    }


}
