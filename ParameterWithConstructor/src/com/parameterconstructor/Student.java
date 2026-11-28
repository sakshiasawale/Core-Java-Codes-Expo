package com.parameterconstructor;

public class Student {

	//global
	int roll_no;
	String name;
	String address;
	double marks;
	long contact;
	char grade;
	
	Student(int stdroll_no,String stdname,String stdaddress,double studentmarks,long studentcontact,char studentgrade)
	{
		System.out.println("Parametrized Constructor");
		roll_no = stdroll_no;
		name = stdname;
		address = stdaddress;
		marks = studentmarks;
		contact = studentcontact;
		grade = studentgrade;
	}
	
	
}
