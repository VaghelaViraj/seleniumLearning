package com.classwork.java;

import java.util.ArrayList;

public class LearningList {

	public static void main(String[] args) {
	
		//ArrayList and LinkList
		// ArrayList : multiple value store with different data type value (interview Qa)
		
		ArrayList number = new ArrayList();
		number.add(10);
		number.add(24.5);
		number.add("Viraj");
	
		System.out.println(number);
		System.out.println(number.size());
		number.remove(1);
		System.out.println(number);
	}

}
