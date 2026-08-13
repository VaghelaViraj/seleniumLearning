package com.classwork.java;

public class LearningInheriitanceC extends LearningInheriitanceB {

	public static void main(String[] args) {

		// one parent and one child : single inheritance
		// multilevel : grand parent, parent and child
		// hirachical : one parent as two child
		// multipal : one child has a two parent : not possible

		LearningInheriitanceC learninginheriitancec = new LearningInheriitanceC();
		learninginheriitancec.add();
		learninginheriitancec.sub();
		
		
		LearningInheriitanceB learninginheriitanceb = new LearningInheriitanceB(); // create obj when use other class like other child 
		learninginheriitanceb.mul();
		
	}

	public void sub() {

		c = a - b;
		System.out.println(c);
	}

}
