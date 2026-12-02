package com;

//Write a Java program to create a class Employee to store and display employee ID, name, and salary.

public class Employee {
	
	int eid;
	String ename;
	float salary;
	
	Employee()
	{
		eid = 30;
		ename = "Sakshi";
		salary = 58090f;
	}

	public static void main(String[] args) {
		Employee e = new Employee();
		System.out.println(e.eid);
		System.out.println(e.ename);
		System.out.println(e.salary);
	}
}
