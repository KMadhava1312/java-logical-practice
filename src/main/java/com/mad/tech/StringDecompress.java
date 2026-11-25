package com.mad.tech;

public class StringDecompress {
	public static void main(String[] args) {

		String str = "a21b3c1";

		for (int i = 0; i < str.length();) {

			// Get character
			char ch = str.charAt(i);
			i++;

			// Get count
			int count = 0;

			while (i < str.length() && Character.isDigit(str.charAt(i))) {
				count = count * 10 + (str.charAt(i) - '0');
				i++;
			}

			// Print character count times
			for (int j = 0; j < count; j++) {
				System.out.print(ch);
			}
		}
	}
}