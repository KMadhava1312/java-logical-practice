package com.mad.tech;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondLargestNum {

	public static void main(String[] args) {
		List<Integer> number = Arrays.asList(4, 50, 40, 7, 8, 9, 30, 56, 28);
		Integer secondlargest = number.stream().distinct().sorted((a, b) -> b.compareTo(a)).skip(1).findFirst().get();
		System.out.println(secondlargest);
		
		Integer secolargest = number.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(secolargest);
	}

}
