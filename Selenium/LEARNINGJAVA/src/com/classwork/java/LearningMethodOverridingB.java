package com.classwork.java;

public class LearningMethodOverridingB extends LearningMethodOverridingA {

	public void methodOverrid() {
		System.out.println("This method from class B");

	}

	public static void main(String[] args) {

		LearningMethodOverridingA learningmethodoverridinga = new LearningMethodOverridingA();
		learningmethodoverridinga.methodOverrid();

		LearningMethodOverridingB learningmethodoverridingb = new LearningMethodOverridingB();
		learningmethodoverridingb.methodOverrid();

	}

}
