package com.paramertermethod;

public class Company {

	public void displayEmployee(Employee e)
	{
		System.out.println(e.eid+" "+e.ename+" "+e.address);
	}
	
	public void displayAllEmployee(AllEmployee all)
	{
		System.out.println(all.Sakshi.eid+" "+all.Sakshi.ename+" "+all.Sakshi.address);
		System.out.println(all.Sauraksha.eid+" "+all.Sauraksha.ename+" "+all.Sauraksha.address);
		System.out.println(all.Tejaswini.eid+" "+all.Tejaswini.ename+" "+all.Tejaswini.address);
	}
	
	public static void main(String[] args) {
		Department d = new Department();
		d.addEmployee();
		d.addAllEmployee();
	}
}
