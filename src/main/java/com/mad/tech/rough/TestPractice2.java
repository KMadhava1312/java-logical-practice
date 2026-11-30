package com.mad.tech.rough;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class TestPractice2 {
	public static void main(String[] args) {

		List<Integer> integers = new ArrayList<Integer>(Arrays.asList(1, 24, 57, 10, 5, 98, 100, 47, 89, 36, 58));
		// Collections.sort(integers);
		Collections.sort(integers, new NumberComarator());
		System.out.println(integers);

		System.out.println("Sorting elements decending....");
		Collections.sort(integers, Comparator.reverseOrder());
		System.out.println(integers);

		List<String> letters = new ArrayList<String>(Arrays.asList("P", "J", "Y", "R", "H", "E", "G", "D"));
		Collections.sort(letters);
		System.out.println(letters);

		List<String> names = new ArrayList<String>(Arrays.asList("Parrot", "Peacock", "Pig", "Pen", "J", "Y", "R", "H",
				"E", "G", "D", "Apple", "Ape", "Axe"));
		Collections.sort(names);
		System.out.println(names);

		// Sort employees by salary in ascending order.
		List<Employee> list = new ArrayList<>(
				Arrays.asList(new Employee(102, "Madhava", 50000.020), new Employee(100, "Ashok", 147580.00),
						new Employee(452, "Bharath", 7854900.00), new Employee(105, "Ravi", 35000.00),
						new Employee(108, "Kiran", 50000.020), new Employee(110, "Anil", 90000.00),
						new Employee(115, "Suresh", 25000.00), new Employee(120, "Priya", 120000.00),
						new Employee(125, "Arjun", 50000.00), new Employee(130, "Divya", 75000.00),
						new Employee(135, "Vijay", 35000.00), new Employee(140, "Kavya", 200000.00)));

		Collections.sort(list, new SortingEmployee());
		System.out.println("Sort employees by salary in ascending order.");
		System.out.println(list);

		// Sort employees by salary in descending order.

		Collections.sort(list, new SortingEmployee().reversed());
		System.out.println("Sort employees by salary in decending order.");
		System.out.println(list);

		// Sort employees by name alphabetically.

		Collections.sort(list, new SortingEmployeeName());
		System.out.println("Sort employees by name alphabetically.");
		System.out.println(list);

		// 1. Salary ascending
		list.sort(Comparator.comparingDouble(Employee::getSalary));
 
		// 2. Salary descending
		list.sort(Comparator.comparingDouble(Employee::getSalary).reversed());

		// 3. Name alphabetical order
		list.sort(Comparator.comparing(Employee::getName));
		
		//Interviewer: Suppose two employees have the same salary. Sort them using these conditions:
			//1. First, salary in ascending order.

			//2. If salary is equal, sort by employee name alphabetically.

			List<Employee> sortedList = list.stream()
			    .sorted(
			        Comparator.comparingDouble(Employee::getSalary)
			                  .thenComparing(Employee::getName)
			    )
			    .collect(Collectors.toList());

			sortedList.forEach(System.out::println);


			//============================================
			List<Employee> sortedList1 = list.stream()
			    .sorted(
			        Comparator.comparingDouble(Employee::getSalary).reversed()
			                  .thenComparing(Employee::getName)
			    )
			    .collect(Collectors.toList());

			sortedList1.forEach(System.out::println);
		
		//-------------------------------------------------------------------------------------------------------------------

		// Remove duplicates and sort

		List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 10, 40, 30, 20, 50, 60, 50, 70));
		List<Integer> removeDistSort = numbers.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println("Remove duplicates and sort...."+removeDistSort);

		//Find the second-highest and third-highest distinct numbers.
		List<Integer> secondndAnd3numbers = new ArrayList<>(Arrays.asList(10, 20, 10, 40, 30, 20, 50, 60, 50, 70));
		Integer second_highest = numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
		System.out.println(second_highest);
		
		Integer thr3D_highest = numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(2).findFirst().orElse(null);
		System.out.println(thr3D_highest);
		
		// Second-highest distinct salary/value

		// Multiple-field sorting

		// Map sorting by key 

		// Map sorting by value
		
		
		
		
		
		
		
		
		
		
		
		Collections.sort(list, Comparator.comparingDouble(Employee::getSalary).reversed());
		
		Collections.sort(list, Comparator.comparing(Employee::getName));
		
		
		
		
		
		 //1. remove duplicate the list,
		 //2. sort the list
		 //3.find largest and second-highest, 3rd-highest elements from the list

			List<Integer> numbers1 = new ArrayList<>(Arrays.asList(10, 20, 10, 40, 30, 20, 50, 60, 50, 70));
			System.out.println("after ........distElements......................"+numbers1);
			List<Integer> distElements = numbers1.stream().distinct().collect(Collectors.toList());
			System.out.println("after ........distElements......................"+distElements);
			System.out.println("Before sorting");
			List<Integer> sortElet = distElements.stream().sorted().collect(Collectors.toList());
			System.out.println("After sorting......"+sortElet);
			
			//3.find largest and second-highest, 3rd-highest elements from the list
			
			List<Integer> sortEletRev = distElements.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
			
			System.out.println("largest...................."+sortEletRev);
			
			Integer largest = distElements.stream().sorted(Comparator.reverseOrder()).skip(0).findFirst().orElse(null);
			System.out.println("largest...................."+largest);
		
			
			Integer s2Condlargest = distElements.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
			System.out.println("largest...................."+s2Condlargest);
		
			
			Integer t3rdlargest = distElements.stream().sorted(Comparator.reverseOrder()).skip(2).findFirst().orElse(null);
			System.out.println("largest...................."+t3rdlargest);
			
			//Interviewer: Given a list of integers, find the second-highest number without using sorted().

		
			List<Integer> numbersMad = Arrays.asList(10, 20, 10, 40, 30, 20, 50, 60, 50, 70);
			Integer secondHighest = numbers.stream().distinct().reduce((a, b) -> a > b ? a : b).orElse(null);
			System.out.println(secondHighest);
		
			
			employees.sort(Comparator.comparing(Employee::getDepartment).thenComparing(Employee::getSalary).reversed()).thenComparing(Employee::getName));
		
		
		
		
		
		
		
		
			
			
			
			
			
			
			
			
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}
}

class NumberComarator implements Comparator<Integer> {

	@Override
	public int compare(Integer o1, Integer o2) {
		return (o1 < o2) ? -1 : (o2 < o1) ? 1 : 0;
	}

}

class SortingEmployee implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		return Double.compare(o1.getSalary(), o2.getSalary());
	}
}

class SortingEmployeeName implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		return o1.getName().compareTo(o2.getName());
	}
}

class Employee {
	private int id;
	private String name;
	private double salary;

	public Employee() {
		super();
	}

	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name, salary);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return id == other.id && Objects.equals(name, other.name)
				&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

}