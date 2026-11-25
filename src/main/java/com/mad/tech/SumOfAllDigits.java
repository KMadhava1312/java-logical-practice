package com.mad.tech;

public class SumOfAllDigits {
	public static void main(String[] args) {
		int input =12345;
		int sumOfAllDigits = String.valueOf(input).chars().map(Character::getNumericValue).sum();
		System.out.println(sumOfAllDigits);
	}

}
