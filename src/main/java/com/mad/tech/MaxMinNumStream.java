package com.mad.tech;

import java.util.Arrays;
import java.util.List;

public class MaxMinNumStream {
	public static void main(String[] args) {
		List<Integer> number = Arrays.asList(9, 8, 7, 5, 6, 7, 3, 4, 2, 1, 5);
		int max = number.stream().mapToInt((num) -> num.intValue()).max().getAsInt();
		System.out.println(max);
		
		int min = number.stream().mapToInt((num) -> num.intValue()).min().getAsInt();
		System.out.println(min);
	}

}
