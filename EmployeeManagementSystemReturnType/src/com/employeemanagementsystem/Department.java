package com.employeemanagementsystem;

public class Department {
	
	public Employee addEmployee()
	{
		Employee e = new Employee();
		e.eid = 22;
		e.name = "Tejuu";
		e.salary = 1000000;
		return e;
	}
	
	public AllEmployee addAllEmployee()
	{
		AllEmployee all = new AllEmployee();
		all.Sakshi.eid = 29;
		all.Sakshi.name = "SAKSHI";
		all.Sakshi.salary = 50000;
		
		all.Sauraksha.eid = 30;
		all.Sauraksha.name = "SAURAKSHA";
		all.Sauraksha.salary = 45000;
		
		all.Akshada.eid = 31;
		all.Akshada.name = "AKSHADA";
		all.Akshada.salary = 40000;
		
		all.Riya.eid = 32;
		all.Riya.name = "RIYA";
		all.Riya.salary = 35000;
		
		return all;
	}

}
