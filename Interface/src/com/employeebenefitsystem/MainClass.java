package com.employeebenefitsystem;

public class MainClass {

	public static void main(String[] args) {
		
		Employee employee;
		
		System.out.println("...Full Time Employee...");
		employee = new FullTimeEmployee();
		System.out.println("Salary is:"+employee.calculateSalary());
		System.out.println("Benefit is:"+employee.getBenefits());
		System.out.println();
		
		System.out.println("...Part Time Employee...");
		employee = new PartTimeEmployee();
		System.out.println("Salary is:"+employee.calculateSalary());
		System.out.println("Benefit is:"+employee.getBenefits());
		System.out.println();
		
		System.out.println("...Contract Employee...");
		employee = new ContractEmployee();
		System.out.println("Salary is:"+employee.calculateSalary());
		System.out.println("Benefit is:"+employee.getBenefits());
	}
}
