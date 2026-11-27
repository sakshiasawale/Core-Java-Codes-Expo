package com.paramertermethod;

public class Department {
	
	Company c = new Company();
	public void addEmployee()
	{
		System.out.println("Single Employee");
		
		Employee e = new Employee();
		e.eid = 100;
		e.ename="Abc";
		e.address = "Pune";
		
		
		c.displayEmployee(e);
	}
	
	public void addAllEmployee()
	{
		
		System.out.println("Multiple Employee");
		AllEmployee all = new AllEmployee();
		all.Sakshi.eid = 10;
		all.Sakshi.ename="SAKSHI";
		all.Sakshi.address="Takve BK";
		
		all.Sauraksha.eid=11;
		all.Sauraksha.ename="SAURAKSHA";
		all.Sauraksha.address="Lonavala";
		
		all.Tejaswini.eid=12;
		all.Tejaswini.ename="TEJAWINI";
		all.Tejaswini.address="Vadogan";
		
		c.displayAllEmployee(all);
	}
}
