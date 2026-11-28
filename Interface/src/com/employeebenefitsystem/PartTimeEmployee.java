package com.employeebenefitsystem;

public class PartTimeEmployee implements Employee {

	@Override
	public double calculateSalary() {
		double salary = 15000;
		int workingdays = 20;
		int hours = 6;
		return salary * workingdays* hours;
	}

	@Override
	public String getBenefits() {
		
		return "Weekend Off , Employee Discount , Free snaks";
	}

}
