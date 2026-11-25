package com.mad.tech;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertUpperLowerCaseStringUsingStreams {
	public static void main(String[] args) {
		String name = "Ashok";
		System.out.println(name.toUpperCase());

		List<String> names = Arrays.asList("Ashok", "Fish", "Gun", "Cat", "Hourse", "Ink", "King", "Bat");
		List<String> collect = names.stream().map(nam -> nam.toUpperCase()).collect(Collectors.toList());
		System.out.println(collect);
		
		List<String> collect2 = names.stream().map(nam -> nam.toLowerCase()).collect(Collectors.toList());
		System.out.println(collect2);
	}

}
