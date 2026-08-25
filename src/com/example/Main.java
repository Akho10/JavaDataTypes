package com.example;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
//		Student student = new Student();
		StudentInterface simpl = new StudentInterfaceImpl();
		
		int choice = 0;

		
		System.out.println("======Welcome to student marks calculator======");
		try {
		System.out.println("Enter student name: ");
		String name = sc.nextLine();
		System.out.println("Enter student surname: ");
		String surname = sc.nextLine();
		System.out.println("Enter student age: ");
		int age = sc.nextInt();
		System.out.println("Enter student mark: ");
		double mark = sc.nextDouble();
		
		
		char grade = simpl.assignGrade(mark);
		boolean passed = simpl.hasPassed(mark);
		do {
		System.out.println("\n1.Get student grade ");
		System.out.println("2.Has student passed? ");
		System.out.println("3.Get student info ");
		System.out.println("4.Exit program: ");
		System.out.println("Enter your choice: ");
		choice = sc.nextInt();

		switch (choice) {
		//calc grade
		case 1:
			
			System.out.println(name +"'s grade is: "+ grade);
			break;
			//has student passed?
		case 2:
			System.out.println("Has student passed? "+ passed);
			break;
			
		case 3:

			System.out.println("\n===Student info===\n");
			System.out.println("Student name: " + name);
			System.out.println("Student surname: " + surname);
			System.out.println("Student age: "+ age);
			System.out.println("Student mark: " + mark);
			System.out.println("Student grade: " + grade);
			System.out.println("Did student pass?: " + passed);
			break;
		case 4:
			choice = 4;
			sc.close();
			System.out.println("Closing........");
			break;

		default:
			System.out.println("Invalid choice. Please enter from 1/2/3/4");
			break;
		}
		}
		while(choice !=4);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

		
	}

}
