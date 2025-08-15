package com.quiz.interfaces;

import java.util.List;

import com.quiz.model.QuizQuestions;
import com.quiz.model.User;

public interface Quiz {
	
	void loadQuestions();
	void startQuiz(User user);
	void addQuestion(QuizQuestions questions);
	void deleteQuestion(int id);
	List<QuizQuestions> getAllQuestions();

}
