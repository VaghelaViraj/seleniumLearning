package com.classwork.java;

public class LearningEncapulation {

	String name;

	public static void main(String[] args) {

		// data hinding and data wraping : Encapulation
		// providing security

		LearningEncapulation learningencapulation = new LearningEncapulation();
		learningencapulation.setName("Viraj");
		learningencapulation.getName();
		System.out.println(learningencapulation.getName());
	}

	public void setName(String firstname) {
		name = firstname;

	}

	public String getName() {
		return name;

	}

}
