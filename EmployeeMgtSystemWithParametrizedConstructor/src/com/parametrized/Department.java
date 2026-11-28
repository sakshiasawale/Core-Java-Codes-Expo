package com.parametrized;

public class Department {

	Employee e = new Employee(121,"Sakshi","Takve BK",95000.0, 22);
	
	Department()
	{
		System.out.println("=====Employee Details=======");
		System.out.println("Employee Id:"+e.eid);
		System.out.println("Employee Name:"+e.ename);
		System.out.println("Employee Address:"+e.address);
		System.out.println("Employee Salary:"+e.salary);
		System.out.println("Employee Age:"+e.age);
	}
	
}
