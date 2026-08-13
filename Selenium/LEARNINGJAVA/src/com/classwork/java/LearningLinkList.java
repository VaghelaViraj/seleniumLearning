package com.classwork.java;

import java.util.Arrays;
import java.util.List;

public class LearningLinkList {

	public static void main(String[] args) {
		
		//Data type fix that time use linklist
		
		List<String> name = Arrays.asList("abc", "dfc", "qwe","poi", "ikl","uhb");
		for (String getName : name) {
			if(getName.equals("qwe")) {
				System.out.println("Value Match");
				break;
			} else {
				System.out.println(getName);
			}
			
		}
		
		

	}

}
