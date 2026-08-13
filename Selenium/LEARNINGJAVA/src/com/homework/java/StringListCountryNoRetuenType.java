package com.homework.java;

import java.util.ArrayList;

public class StringListCountryNoRetuenType {

	public static void main(String[] args) {

		ArrayList<String> countries = new ArrayList<>();
		countries.add("India");
		countries.add("USA");
		countries.add("Russia");
		countries.add("UK");
		countries.add("Brazil");
		
		searchCountry(countries);

	}

	public static void searchCountry(ArrayList<String> countries) {
		for (String country : countries) {
			System.out.println(country);

			if (country.equalsIgnoreCase("Brazil")) {
				System.out.println("Brazil found! Loop terminated.");
				break;
			}
		}
	}

}
