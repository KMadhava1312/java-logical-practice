package com.mad.tech;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringCompression {

	public static void main(String[] args) {
		String input = "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAABBBBCCDDFFFGG";

		HashMap<Character, Integer> map = new HashMap<>();

		for (int i = 0; i < input.length(); i++) {
			if (map.containsKey(input.charAt(i))) {
				map.put(input.charAt(i), map.get(input.charAt(i)) + 1);
			}
			else {
				map.put(input.charAt(i), 1);
			}
		}
		System.out.println(map);
		map.forEach((key,value)->System.out.print(key+""+value));
		
		Map<Character, Long> map1 = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()));
		System.out.println(map1);
		
		//StringCompression
		map1.forEach((key,value)->System.out.print(key+""+value));

	}
}
