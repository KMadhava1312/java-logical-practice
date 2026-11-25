package com.mad.tech;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

public class MorningTest {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter number ");
		int num = scanner.nextInt();

		int first = 0;
		int second = 1;
		int next = 0;

		for (int i = 0; i < num; i++) {
			System.out.println(first + " ");
			next = first + second;
			first = second;
			second = next;
		}
	}
}
