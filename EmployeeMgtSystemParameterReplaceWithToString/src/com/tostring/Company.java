package com.tostring;


public class Company {

	
	
	public static void main(String[] args) {
		Employee e = new Employee();
		System.out.println("Single Employee");
		System.out.println(e);
		
		AllEmployee all = new AllEmployee();
		System.out.println("Multiple Employee");
		System.out.println(all);
				
	}
}
