package com.mad.tech;

import java.util.Arrays;

public class LongestCommonPrefix {

	public static void main(String[] args) {

		String[] input1 = { "flower", "flow", "flight" };
		String[] input2 = { "dog", "racecar", "car" };
		String[] input3 = { "interspecies", "interstellar", "interstate" };
		System.out.println(longestCommonPrefix(input1));
		System.out.println(longestCommonPrefix(input2));
		System.out.println(longestCommonPrefix(input3));
	}

	public static String longestCommonPrefix(String[] strs) {
		// CHECK → SORT → PICK → COMPARE → RETURN
		if (strs == null || strs.length == 0) {
			return "";
		}

		Arrays.sort(strs);

		String first = strs[0];
		String last = strs[strs.length - 1];

		int i = 0;

		while (i < first.length() && i < last.length() && first.charAt(i) == last.charAt(i)) {
			i++;
		}

		return first.substring(0, i);
	}
}