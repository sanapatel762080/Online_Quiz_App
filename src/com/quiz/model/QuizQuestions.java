package com.quiz.model;

import java.util.List;

public class QuizQuestions {
	private int id;
	private String questions;
	private List<String> options;
	private int correctOption;
	public QuizQuestions(int id, String questions, List<String> options, int correctOption) {
		super();
		this.id = id;
		this.questions = questions;
		this.options = options;
		this.correctOption = correctOption;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getQuestions() {
		return questions;
	}
	public void setQuestions(String questions) {
		this.questions = questions;
	}
	public List<String> getOptions() {
		return options;
	}
	public void setOptions(List<String> options) {
		this.options = options;
	}
	public int getCorrectOption() {
		return correctOption;
	}
	public void setCorrectOption(int correctOption) {
		this.correctOption = correctOption;
	}
	
	public boolean isCorrectAnswer(int userAnswerIndex)
	{
		return this.correctOption == userAnswerIndex;
	}

}
