package com.mad.tech;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestPractice {
	public static void main(String[] args) {
		List<Integer> integers = new ArrayList<Integer>(Arrays.asList(1, 24, 57, 10, 5, 98, 100, 47, 89, 36, 58));
		// Collections.sort(integers);
		Collections.sort(integers, new NumberComarator1());
		System.out.println(integers);
	}

}

class NumberComarator1 implements Comparator<Integer> {

	@Override
	public int compare(Integer o1, Integer o2) {
		return (o1 < o2) ? -1 : (o2 < o1) ? 1 : 0;
	}

}
