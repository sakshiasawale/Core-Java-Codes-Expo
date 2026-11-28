 package com.parametrized;

public class Employee {

	int eid;
	String ename;
	String address;
	double salary;
	int age;
	
	Employee(int empeId,String empeName,String empAddress,double empSalary,int empAge)
	{
		eid = empeId;
		ename = empeName;
		address = empAddress;
		salary = empSalary;
		age = empAge;
	}
	
}
