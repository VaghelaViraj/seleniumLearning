package com.homework.java;

import java.util.Scanner;

public class UserInputMultiplication {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);

		System.out.print(" Enter the Value 1 : ");
		long mul1 = input.nextLong();

		System.out.print(" Enter the Value 2 : ");
		long mul2 = input.nextLong();

		long total = mul1 * mul2;

		System.out.println(" Total Value = " + total);
		input.close();

	}

}
