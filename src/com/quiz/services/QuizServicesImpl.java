package com.quiz.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import com.quiz.interfaces.Quiz;
import com.quiz.model.QuizQuestions;
import com.quiz.model.User;

public class QuizServicesImpl implements Quiz{
	private List<QuizQuestions> questions = new ArrayList<>();
	private Scanner sc = new Scanner(System.in);

	@Override
	public void loadQuestions() {
		questions.add(new QuizQuestions(1, "Who invented Java Programming?", Arrays.asList("Guido van Rossum" ,"James Gosling" ,"Dennis Ritchie", "Bjarne Stroustrup"),1));
		questions.add(new QuizQuestions(2, "Which one of the following is not a Java feature?", Arrays.asList("Object-oriented","Use of pointers", "Portable", "Dynamic and Extensible"), 1));
		questions.add(new QuizQuestions(3, " Which of these cannot be used for a variable name in Java?", Arrays.asList("identifier & keyword", "identifier", "keyword","none of the mentioned"), 2));
		questions.add(new QuizQuestions(4, "Which of these are selection statements in Java?", Arrays.asList("break","continue", "for()","if()"), 3));
		
		
}

	@Override
	public void startQuiz(User user) {
		int score = 0;
		for(QuizQuestions q : questions)
		{
			System.out.println("\nQ"+q.getId()+" :"+q.getQuestions());
			List<String> opts = q.getOptions();
			for(int i=0; i<opts.size(); i++)
			{
				System.out.println((i+1)+". "+opts.get(i));
			}
			
			System.out.println("Your answer :");
			int ans = sc.nextInt() - 1;
			
			if(q.isCorrectAnswer(ans))
			{
				System.out.println("Correct");
				score++;
			}else {
				System.out.println("Wrong ! correct answer :"+opts.get(q.getCorrectOption()));
			}
		}
		user.setScore(score);
		
	}

	@Override
	public void addQuestion(QuizQuestions question) {
		questions.add(question);
		System.out.println("Question added successfully...");
		
	}

	@Override
	public void deleteQuestion(int id) {
		questions.removeIf(q -> q.getId() == id);
        System.out.println("Question deleted successfully!");

	}

	@Override
	public List<QuizQuestions> getAllQuestions() {
		return questions;
	}
	

}
