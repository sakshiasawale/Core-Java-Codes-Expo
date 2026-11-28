package com.parameterconstructor;

public class Main {

	public static void main(String[] args) {
		Student s = new Student(10, "ABC", "Pune", 80.0, 1234567890, 'A');
		System.out.println(s.roll_no);
		System.out.println(s.name);
		System.out.println(s.address);
		System.out.println(s.marks);
		System.out.println(s.contact);
		System.out.println(s.grade);
		
		Employee e = new Employee(101,"Sakshi",50000.0);
		System.out.println(e.eid);
		System.out.println(e.ename);
		System.out.println(e.salary);
		
	}
}
