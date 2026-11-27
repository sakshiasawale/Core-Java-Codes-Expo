package com.employeemanagementsystem;

public class Company {

	public static void main(String[] args) {
		Department d = new Department();
		Employee e = d.addEmployee();
		System.out.println("Employee id :"+e.eid+"Employee name :"+" "+e.name+" "+"Employee Salary :"+e.salary);
		
		AllEmployee a = d.addAllEmployee();
		System.out.println("Employee id :"+a.Sakshi.eid+" "+"Employee name :"+a.Sakshi.name+" "+"Employee Salary :"+a.Sakshi.salary);
		System.out.println("Employee id :"+a.Sauraksha.eid+"Employee name :"+" "+a.Sauraksha.name+" "+"Employee Salary :"+a.Sauraksha.salary);
		System.out.println("Employee id :"+a.Akshada.eid+"Employee name :"+" "+a.Akshada.name+" "+"Employee Salary :"+a.Akshada.salary);
		System.out.println("Employee id :"+a.Riya.eid+"Employee name :"+" "+a.Riya.name+" "+"Employee Salary :"+a.Riya.salary);
	}
}
