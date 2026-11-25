package com.mad.tech;

public class StringReverse {
	public static void main(String[] args) {

		String input = "Madhava";
		String result = "";
		for (int i = input.length() - 1; i >= 0; i--) {
			result = result + input.charAt(i);
		}
		System.out.println(result);

		// toCharArray() method()

		char[] charArray = input.toCharArray();
		for (int i = charArray.length - 1; i >= 0; i--) {
			System.out.print(charArray[i]);
		}

		// using StringBuider
		StringBuilder sb = new StringBuilder();
		for (int i = input.length() - 1; i >= 0; i--) {
			sb = sb.append(input.charAt(i));

		}
		System.out.println("using java string builder ...." + sb);
		

		String reversed = input.chars()
				.mapToObj(c -> String.valueOf((char) c))
		        .reduce("", (s1, s2) -> s2 + s1);

		System.out.println(reversed);

	}
}
