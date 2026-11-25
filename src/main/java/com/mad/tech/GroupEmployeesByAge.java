package com.mad.tech;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupEmployeesByAge {

	public static void main(String[] args) {

		List<Employee> employees = Arrays.asList(

				new Employee(1, "Ramesh", 30), new Employee(2, "Umesh", 28), new Employee(3, "Sanjay", 32),
				new Employee(4, "Raju", 35), new Employee(5, "Ram", 30), new Employee(6, "John", 28));

		Map<Integer, List<Employee>> map = employees.stream().collect(Collectors.groupingBy(Employee::getAge));

		map.forEach((key, value) -> {
			System.out.println("Age: " + key);
			System.out.println("List of employees: " + value);
		});
	}
}
