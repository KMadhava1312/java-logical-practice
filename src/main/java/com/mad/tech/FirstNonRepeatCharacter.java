package com.mad.tech;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatCharacter {

	public static void main(String[] args) {
		String input = "AABCDBE";

		// Approach 1
		for (int i = 0; i < input.length(); i++) {
			boolean unique = true;
			for (int j = 0; j < input.length(); j++) {
				if (i != j && input.charAt(i) == input.charAt(j)) {
					unique = false;
				}
			}

			if (unique) {
				System.out.println(input.charAt(i));
				break;
			}
		}
//================================================================================================================================
		// Approach-2
		Map<Character, Integer> map = new HashMap<>();
		for (int i = 0; i < input.length(); i++) {

			if (map.containsKey(input.charAt(i))) {
				map.put(input.charAt(i), map.get(input.charAt(i)) + 1);
			} else {
				map.put(input.charAt(i), 1);
			}
		}
		System.out.println(map);

		for (Entry<Character, Integer> entrySet : map.entrySet()) {
			if (entrySet.getValue() == 1) {
				System.out.println(entrySet.getKey());
				break;
			}
		}

		// Approach 3
		LinkedHashMap<Character, Long> collect = input.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

		Optional<Character> first = collect.entrySet().stream().filter(entry -> entry.getValue() == 1)
				.map(entry -> entry.getKey()).findFirst();

		System.out.println(first);

	}
}
