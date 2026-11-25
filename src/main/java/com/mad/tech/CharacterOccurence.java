package com.mad.tech;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterOccurence {

	public static void main(String[] args) {
		String input = "hello";

		Map<Character, Integer> map = new LinkedHashMap<>();
		/*for (char ch : input.toCharArray()) {
			if (map.containsKey(ch)) {
				map.put(ch, map.get(ch) + 1);
			} else {
				map.put(ch, 1);
			}
		}*/
			
		for(char ch : input.toCharArray()) {
			map.put(ch, map.getOrDefault(ch,0)+ 1);
			
		}

		System.out.println("1111"+map);
		
		Map<Character, Long> map1 = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(ch -> ch, LinkedHashMap::new,Collectors.counting()));
		//Map<Character, Long> map1 = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println("2222"+map1);
		
		//StringCompression
		map1.forEach((key,value)->System.out.print(key+""+value));
		
	}
}