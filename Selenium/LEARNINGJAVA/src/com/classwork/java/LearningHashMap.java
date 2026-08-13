package com.classwork.java;

import java.util.HashMap;

public class LearningHashMap {

	public static void main(String[] args) {
		
		HashMap<Integer, String> student = new HashMap<Integer, String>();
		student.put(1, "Viraj");
		student.put(2, "raj");
		student.put(3, "Test");
		student.put(4, "Run");
		
		System.out.println(student);
		System.out.println(student.size());
		
		student.remove(1);
		System.out.println(student.size());
		System.out.println(student);
	}

}
