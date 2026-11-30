package com.mad.tech.mappractice;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class MapPractice {
	public static void main(String[] args) {

		Map<Integer, Employee> employees = new HashMap<>();

		employees.put(101, new Employee(101, "Ravi", "IT", 75000));
		employees.put(102, new Employee(102, "Kiran", "HR", 55000));
		employees.put(103, new Employee(103, "Arjun", "IT", 95000));
		employees.put(104, new Employee(104, "Priya", "Finance", 85000));
		employees.put(105, new Employee(105, "Sneha", "HR", 65000));
		employees.put(106, new Employee(106, "Rahul", "IT", 95000));
		employees.put(107, new Employee(107, "Divya", "Finance", 70000));
		employees.put(108, new Employee(108, "Manoj", "IT", 60000));
		employees.put(109, new Employee(109, "Anil", "HR", 55000));
		employees.put(110, new Employee(110, "Sita", "Finance", 90000));

		// Map iteration
		employees.entrySet().stream().forEach(entry -> {
			System.out.println("Key..." + entry.getKey() + "  Value  :" + entry.getValue());
		});

		// Sorting the based Key and Values acending order

		employees.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparing(Employee::getSalary)))
				.forEach(System.out::println);

		System.out.println("Hello...................");
		// Decending order
		employees.entrySet().stream()
				.sorted(Map.Entry.comparingByValue(Comparator.comparing(Employee::getSalary).reversed()))
				.forEach(System.out::println);

		// MultiFiled Sorting
		employees.entrySet().stream()
				.sorted(Map.Entry.comparingByValue(Comparator.comparing(Employee::getSalary).reversed()
						.thenComparing(Employee::getName).thenComparingInt(Employee::getId)))
				.forEach(System.out::println);

		// find highest sal

		employees.values().stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder())
				.findFirst().ifPresent(System.out::println);
		// second highsal
		employees.values().stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder()).skip(1)
		.findFirst().ifPresent(System.out::println);
				
		// 3rd highsal
		employees.values().stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder()).skip(2)
		.findFirst().ifPresent(System.out::println);
		
		//1. Department-wise highest salary
		Map<String, Double> deptHighestSalary = employees.values().stream()
		    .collect(Collectors.groupingBy(
		        Employee::getDepartment,
		        Collectors.collectingAndThen(
		            Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
		            e -> e.get().getSalary()
		        )
		    ));

		deptHighestSalary.forEach((dept, salary) ->
		    System.out.println(dept + " : " + salary));


		//2. Department-wise total salary
		Map<String, Double> deptTotalSalary = employees.values().stream()
		    .collect(Collectors.groupingBy(
		        Employee::getDepartment,
		        Collectors.summingDouble(Employee::getSalary)
		    ));

		deptTotalSalary.forEach((dept, salary) ->
		    System.out.println(dept + " : " + salary));


		//3. Department-wise average salary
		Map<String, Double> deptAvgSalary = employees.values().stream()
		    .collect(Collectors.groupingBy(
		        Employee::getDepartment,
		        Collectors.averagingDouble(Employee::getSalary)
		    ));

		deptAvgSalary.forEach((dept, salary) ->
		    System.out.println(dept + " : " + salary));

	}
}

class Employee {
	private int id;
	private String name;
	private String department;
	private double salary;

	public Employee(int id, String name, String department, double salary) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return id + " | " + name + " | " + department + " | " + salary;
	}
}