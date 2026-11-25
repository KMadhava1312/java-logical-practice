package com.mad.tech;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringReverseWordsStreams {
	public static void main(String[] args) {
		String input = "Hello Java World";
		String collect = Stream.of(input.split(" ")).map(word -> new StringBuilder(word).reverse().toString())
				.collect(Collectors.joining(" "));
		System.out.println(collect);
	}

}
