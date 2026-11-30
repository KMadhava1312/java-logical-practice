package com.mad.tech;

public class TestPractice {
	public static void main(String[] args) {

	}

}

class Staff {
	private int id;
	private String name;
	private String department;
	private double salary;

	public Staff(int id, String name, String department, double salary) {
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
