package com.mad.tech;

import java.util.Arrays;

public class AnagramCheck {

	public static void main(String[] args) {

		//Anagram = Same letters + Same count + Different order
		
		//listen → silent  , triangle →	integral
	
		String str1 = "listen";
		String str2 = "silent";

		char[] arr1 = str1.toCharArray();
		char[] arr2 = str2.toCharArray();

		Arrays.sort(arr1);
		Arrays.sort(arr2);

		if (Arrays.equals(arr1, arr2)) {
			System.out.println("Anagram");
		} else {
			System.out.println("Not Anagram");
		}
	}
}