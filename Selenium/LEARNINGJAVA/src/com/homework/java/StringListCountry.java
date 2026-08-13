package com.homework.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringListCountry {

	public static void main(String[] args) {

		ArrayList<String> countries = new ArrayList<>();
		countries.add("India");
		countries.add("Brazil");
		countries.add("Russia");
		countries.add("UK");
		countries.add("USA");

		for (String country : countries) {
			System.out.println(country);

			if (country.equals("Brazil")) {
				System.out.println("Brazil found!");
				break;
			}
		}
	}

}
