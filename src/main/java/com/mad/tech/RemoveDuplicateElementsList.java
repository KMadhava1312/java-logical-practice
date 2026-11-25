package com.mad.tech;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicateElementsList {
	public static void main(String[] args) {
		List<Integer> number = Arrays.asList(1, 4, 5, 1, 2, 4, 5);
		List<Integer> uniqueNumbers = number.stream().distinct().collect(Collectors.toList());
		System.out.println(uniqueNumbers);
		
		List<String> fruits = Arrays.asList("Apple","Banana","Apple","Orange");
		List<String> uniqueFruits = fruits.stream().distinct().collect(Collectors.toList());
		System.out.println(uniqueFruits);
	}

}
