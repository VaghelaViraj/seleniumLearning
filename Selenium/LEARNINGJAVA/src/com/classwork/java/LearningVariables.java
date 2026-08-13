package com.classwork.java;

public class LearningVariables {
	
	int b = 20; // it is a global variable 
	static int c = 30; // it is static variable 
	
	public static void main(String[] args) {
			
		/*
		  - Variable means Allocated space in memory
		
		 - It has tree types local, global and static
		
		- local variable : A variable which declared inside method is knows as local variable 
		- scope of local variable is only within the method 
		
		- Global variable : a variable which is declared inside the class but outside the method is knows as global variable 
		-  it is also knows as instance variable
		- Global variable is access everywhere  in class except static 
		
		- static variable : can be declared by adding static word 
		- static variable can be called static and not static method both 
		
		 - non static variable can only  be called in non static method 
		
		*/
		
		int a = 10; // it  is a local variable
		System.out.println(a);
		
		LearningVariables learningVariables = new LearningVariables ();
		learningVariables.addition();
		
		System.out.println(c);
		// System.out.println(b); // it will give error because b is non static variable and it will not called in static method 
	}
	
	public void addition() {
		
		//System.out.println(a); // it will give you error because "a" is local variable of main method and we can not access here
		System.out.println(b);
		System.out.println(c);
	}

}
