package com.homework.java;

import java.util.Scanner;

public class LargestOfThree {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);

		System.out.print("Enter first number: ");
		int firstvalue = input.nextInt();

		System.out.print("Enter second number: ");
		int secondvalue = input.nextInt();

		System.out.print("Enter third number: ");
		int thirdvalue = input.nextInt();

		int smallest ; 

		if (firstvalue <=  secondvalue &&  firstvalue <= thirdvalue) {
			smallest = firstvalue;
		} else if (secondvalue <= firstvalue && secondvalue <= thirdvalue )
		{
			smallest = secondvalue;
		} else {
			smallest = thirdvalue ;
		}

		System.out.println("Smallest Number is : " + smallest);

	}

}
