package com.mad.tech;

import java.util.Arrays;

public class FindSameDigitsArray {

	public static boolean hasSameDigits(int num) {

		String str = String.valueOf(num);

		for (int i = 1; i < str.length(); i++) {

			if (str.charAt(i) != str.charAt(0)) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {

		int[] arr = { 2222, 3353, 4434, 5333, 777, 1234 };

		Arrays.stream(arr).filter(num -> hasSameDigits(num)).forEach(num -> System.out.println(num));
		// Arrays.stream(arr).filter(FindSameDigitsArray::hasSameDigits).forEach(System.out::println);
	}
}