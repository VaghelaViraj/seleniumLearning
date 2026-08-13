package com.classwork.java;

import java.util.Scanner;

public class LearningUserInput {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Please Enter Your Name : ");
		
		String name = input.next();
		System.out.println("Name Entred by User is = " + name);
		
		System.out.println("Please enter your age :");
		int age = input.nextInt();
		System.out.println("Age Entred by User is = " + age);
		input.close();

	}

}
