package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.Question;
import com.Repository.QuestionRepository;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository repo;

    public Question saveQuestion(Question question) {
        return repo.save(question);
    }

    public List<Question> getQuestionByExam(Integer examId) {
        return repo.findByExamId(examId);
    }

    public List<Question> getAllQuestions() {
        return repo.findAll();
    }

    public void deleteQuestion(Integer id) {
        repo.deleteById(id);
    }

    public Question updateQuestion(Integer id, Question question) {

        Question existingQuestion =
                repo.findById(id).orElse(null);

        if (existingQuestion != null) {

            existingQuestion.setQuestionText(question.getQuestionText());
            existingQuestion.setOptionA(question.getOptionA());
            existingQuestion.setOptionB(question.getOptionB());
            existingQuestion.setOptionC(question.getOptionC());
            existingQuestion.setOptionD(question.getOptionD());
            existingQuestion.setCorrectAnswer(question.getCorrectAnswer());

            return repo.save(existingQuestion);
        }

        return null;
    }
}