package com.classwork.java;

public class LearningOverloading {

	public static void main(String[] args) {

		// Methods name is same but argument is different

		LearningOverloading learningOverloading = new LearningOverloading();
		learningOverloading.overLoad(10, 30, 'A');
		learningOverloading.overLoad(5);

	}

	public void overLoad(int a, int b, char c) {
		System.out.println(a + b);

	}

	public void overLoad(int a) {
		System.out.println(a);
	}

}
