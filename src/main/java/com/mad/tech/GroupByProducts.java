package com.mad.tech;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class GroupByProducts {
	public static void main(String[] args) {
		// Create a list of products
		List<Product> products = Arrays.asList(

				new Product(1, "Laptop", "Electronics", 60000), new Product(2, "Mobile", "Electronics", 30000),
				new Product(3, "Shirt", "Clothing", 1500), new Product(4, "Jeans", "Clothing", 2500),
				new Product(5, "Rice", "Grocery", 1000), new Product(6, "Sugar", "Grocery", 500));

		List<Product> electronicProduct = products.stream().filter(produc -> produc.getCategory().equals("Electronics"))
				.collect(Collectors.toList());
		System.out.println(electronicProduct);

		Map<String, List<Product>> collect = products.stream()
				.collect(Collectors.groupingBy(Product::getCategory, TreeMap::new, Collectors.toList()));
		System.out.print(collect);

	}

}
