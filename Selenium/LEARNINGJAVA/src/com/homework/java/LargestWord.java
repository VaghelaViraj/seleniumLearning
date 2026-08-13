package com.homework.java;

public class LargestWord {

	public static void main(String[] args) {
	
		String input = "My name is Rajnandiniba";

        String[] words = input.split(" ");
        String largest = words[0];

        for (String word : words) {
            if (word.length() > largest.length()) {
                largest = word;
            }
        }

        System.out.println("Largest word: " + largest);

	}

}
