package com.tostring;


public class University {

	
	
	public static void main(String[] args) {
		Student s = new Student();
		System.out.println("Single Student Details");
		System.out.println(s);
		
		AllStudent all = new AllStudent();
		System.out.println("Multiple Student Details");
		System.out.println(all);
	}
}
