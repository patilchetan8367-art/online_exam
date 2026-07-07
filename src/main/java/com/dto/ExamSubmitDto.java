package com.dto;

import java.util.List;

public class ExamSubmitDto {
	  private Integer examId;
       private Integer studentId;
	    public Integer getStudentId() {
		return studentId;
	}

	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}

		private List<AnswerDto> answers;

	    public Integer getExamId() {
	        return examId;
	    }

	    public void setExamId(Integer examId) {
	        this.examId = examId;
	    }

	    public List<AnswerDto> getAnswers() {
	        return answers;
	    }

	    public void setAnswers(List<AnswerDto> answers) {
	        this.answers = answers;
	    }
}
