package com.mad.tech;

import java.util.LinkedHashMap;
import java.util.Map;

public class LongestSubstring {

	public static void main(String[] args) {
		lengthOfLongestSubString("abcabcbb");
		lengthOfLongestSubString("pwwkew");
		lengthOfLongestSubString("sdsydfgh");
	}

	public static void lengthOfLongestSubString(String s) {
		String longestSubstring = "";
		int longestSubstringLength = 0;

		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		char[] arr = s.toCharArray();
		for (int i = 0; i < arr.length; i++) {
			char ch = arr[i];
			// CHECK UNIQUE → PUT
			if (!map.containsKey(ch)) {
				// check unique
				map.put(ch, i);
			} else {
				// DUPLICATE → GO BACK
				i = map.get(ch);
				// CLEAR → START AGAIN
				map.clear();
			}
			// CHECK MAX
			if (map.size() >= longestSubstringLength) {
				longestSubstringLength = map.size();
				longestSubstring = map.keySet().toString();
			}
		}
		System.out.println("Length: " + longestSubstringLength);
		System.out.println("Longest Substring: " + longestSubstring);
	}
}
