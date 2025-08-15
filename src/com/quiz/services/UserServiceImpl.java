package com.quiz.services;

import com.quiz.interfaces.UserService;
import com.quiz.model.User;

public class UserServiceImpl implements UserService{

	@Override
	public User registerUser(String username) {
		return new User(username);
	}
	

}
