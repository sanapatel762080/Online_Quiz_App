package com.quiz;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


import com.quiz.interfaces.UserService;
import com.quiz.model.QuizQuestions;
import com.quiz.model.User;
import com.quiz.services.QuizServicesImpl;
import com.quiz.services.UserServiceImpl;

public class Main {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		QuizServicesImpl quizServices = new QuizServicesImpl();
		
		UserService userService = new UserServiceImpl();
		
		quizServices.loadQuestions(); 

		
		while(true)
		{
			System.out.println("\n=== Quiz Application ===");
			System.out.println("1. Admin Login           =");
			System.out.println("2. User Login            =");
			System.out.println("3. Exit                  =");
			System.out.println("Choose above option      =");
			System.out.println("                         =");
			System.out.println("==========================");
			
			int choice = -1;
			
			try {
				 choice = sc.nextInt();
			
			}catch(Exception e)
			{
				System.out.println(e.getMessage());
			}
			sc.nextLine();
			
			switch(choice)
			{
			case 1: 
					System.out.println("Enter admin password");
					String pss = sc.nextLine();
					if(pss.equals("admin123"))
					{
						adminMenu(quizServices, sc);
					}else {
						System.out.println("Invalid Admin Password");
					}
					break;
					
			case 2:
					System.out.println("Enter Your Name :");
					String username = sc.nextLine();
					User user = userService.registerUser(username);
					quizServices.startQuiz(user);
					System.out.println("Your Score : "+user.getScore());
					break;
					
			case 3:
					System.out.println("Exiting...");
					return;
			default : 
					System.out.println("Invalid choice!");
			}
		}
	}
	
	private static void adminMenu(QuizServicesImpl quizService , Scanner sc)
	{
		while(true)
		{
			System.out.println("\n--- Admin Menu ---");
			System.out.println("1. Add Question");
			System.out.println("2. Delete Question");
			System.out.println("3. View All Questions");
			System.out.println("4. Back to Main Menu");
			System.out.println("Enter your choice...");
			
			int choice = sc.nextInt();
			sc.nextLine();
			
	         switch(choice)
	         {
	         case 1 :
	        	 	System.out.println("Enter Question ID :");
	        	 	int id = sc.nextInt();
	        	 	sc.nextLine();
	        	 	
	        	 	System.out.println("Enter Question :");
	        	 	String que = sc.nextLine();
	        	 	
	        	 	List<String> options = new ArrayList<>();
	        	 	for(int i=1; i<=4; i++)
	        	 	{
	        	 		System.out.println("Enter option :"+i+": ");
	        	 		options.add(sc.nextLine());
	        	 	}
	        	 	
	        	 	System.out.println("Enter correct option number(1-4) ");
	        	 	int correctOpt = sc.nextInt()-1;
	        	 	sc.nextLine();
	        	 	quizService.addQuestion(new QuizQuestions(id, que, options, correctOpt));
	        	 	break;
	        	 	
	         case 2:
	        	 	System.out.println("Enter Question Id to delete :");
	        	 	int delId = sc.nextInt();
	        	 	quizService.deleteQuestion(delId);
	        	 	break;
	        	 	
	         case 3 : 
	        	 	for(QuizQuestions q : quizService.getAllQuestions())
	        	 	{
	        	 		System.out.println(q.getId()+": "+q.getQuestions());
	        	 		
	        	 	}
	        	 	break;
	        	 	
	         case 4:
	        	 		return;
	         default :
	        			System.out.println("Invalid Choice :");
	        	 	
	        	 	
	         }
		}
	}

}
