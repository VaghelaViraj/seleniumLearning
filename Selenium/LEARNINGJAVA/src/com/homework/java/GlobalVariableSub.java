package com.homework.java;

public class GlobalVariableSub {

	int a = 20, b = 30;
	
	

	public static void main(String[] args) {

		GlobalVariableSub sub = new GlobalVariableSub();
		sub.subtraction();
	}

	public void subtraction() {
		 int c = a - b;     // ( we can also create variable in the method also.. this way is the better )
		System.out.println(" Total Sub Value : " + c);
		

	}

}
