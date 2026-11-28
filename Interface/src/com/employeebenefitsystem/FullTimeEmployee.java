package com.employeebenefitsystem;

public class FullTimeEmployee implements Employee{

	@Override
	public double calculateSalary() {
		double salary = 5000;
		int workingdays = 30;
		return salary * workingdays;
	}

	@Override
	public String getBenefits() {
		
		return "Health Insurance , Annual Bonus , Free GYM Memebership , Work From Home";
	}

}
