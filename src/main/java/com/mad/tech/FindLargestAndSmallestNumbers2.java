
package com.mad.tech;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindLargestAndSmallestNumbers2 {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(1, 2, 4, 8, 7, 15, 45, 9, 65, 87, 42, 155, 500, 17);

		// Largest three distinct numbers
		Integer largest = numbers.stream().distinct().sorted(Comparator.reverseOrder()).findFirst().get();

		Integer secondLargest = numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();

		Integer thirdLargest = numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(2).findFirst().get();

		// Smallest three distinct numbers
		Integer smallest = numbers.stream().distinct().sorted().findFirst().get();

		Integer secondSmallest = numbers.stream().distinct().sorted().skip(1).findFirst().get();

		Integer thirdSmallest = numbers.stream().distinct().sorted().skip(2).findFirst().get();

		System.out.println("Largest: " + largest);
		System.out.println("Second Largest: " + secondLargest);
		System.out.println("Third Largest: " + thirdLargest);

		System.out.println("Smallest: " + smallest);
		System.out.println("Second Smallest: " + secondSmallest);
		System.out.println("Third Smallest: " + thirdSmallest);
	}
}
