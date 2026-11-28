package com.employeebenefitsystem;

public class ContractEmployee implements Employee {

	@Override
	public double calculateSalary() {
		double salary = 1000;
		int workingdays = 30;
		return salary * workingdays;
	}

	@Override
	public String getBenefits() {
		
		return "Project_Based Payment , Limited Leave , Fixed Contracr Period";
	}

}
