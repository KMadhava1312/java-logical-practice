package com.mad.tech;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class CalculateAge {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Please enter dob in format YYYY-MM-DD");
		String actualDob = scanner.nextLine();
		LocalDate birttday = LocalDate.parse(actualDob);
		LocalDate currentDt = LocalDate.now();
		Period age = Period.between(birttday, currentDt);
		System.out.println("Age as now :" + age.getYears());
	}
}
