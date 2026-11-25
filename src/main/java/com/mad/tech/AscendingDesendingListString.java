package com.mad.tech;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AscendingDesendingListString {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("A", "F", "G", "C", "H", "I", "K", "B");
		List<String> sorted = list.stream().sorted().collect(Collectors.toList());
		System.out.println("Ascending Order: " + sorted);		
		
		List<String> list1 = Arrays.asList("Ashok", "Fish", "Gun", "Cat", "Hourse", "Ink", "King", "Bat");
		List<String> collect = list1.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("Descending Order: " + collect);
	}

}
