package com.homework.java;

import java.util.Scanner;

public class UserInputSubtraction {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);

		System.out.print("Please Enter Value Sub1 : ");

		float sub1 = input.nextFloat();

		System.out.print("Please Enter Value Sub2 : ");

		float sub2 = input.nextFloat();

		float total = sub1 - sub2;

		System.out.println("Total Value = " + total);
		input.close();

	}

}
