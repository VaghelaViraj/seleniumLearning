package com.homework.java;

public class ReverseWord {

	public static void main(String[] args) {

		String input = "My name is Khan";

		String[] words = input.split(" ");
		StringBuilder result = new StringBuilder();

		for (String word : words) {
			StringBuilder sb = new StringBuilder(word);
			result.append(sb.reverse().toString()).append(" ");
		}

		System.out.println(result.toString().trim());

	}

}
