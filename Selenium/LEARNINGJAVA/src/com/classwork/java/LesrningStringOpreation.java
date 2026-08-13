package com.classwork.java;

public class LesrningStringOpreation {

	public static void main(String[] args) {

		String s1 = "This IS a Frist STRINg";
		String s2 = "This IS a SeconD STRINg";

		// Upare and Lower Case

		System.out.println(s1.toUpperCase());
		System.out.println(s2.toLowerCase());

		// Start with end with

		boolean start = s1.startsWith("This");
		System.out.println(start);

		boolean end = s2.endsWith("@");
		System.out.println(end);

		// replace
		String s3 = s1.replace("i", "@");
		System.out.println(s3);

		// substring
		String s4 = s2.substring(0, 9);
		System.out.println(s4);
		
		//convert string to array 
		
		char[] getvalue = s1.toCharArray();
		for(int i =0 ; i < getvalue.length; i++) {
			System.out.println(getvalue[i]);
		}
		
		//String compare
		String s5 = "google chrome";
		String s6 = "chrome";
		
		if(s5.equals(s6)) {
			System.out.println("Match");
		} else {
			System.out.println(" Not Match");
		}
		
		//parsral compare
		if(s5.contains(s6)) {
			System.out.println("Match parsal");
		} else {
			System.out.println(" Not Match parsal");
		}
	}

}
