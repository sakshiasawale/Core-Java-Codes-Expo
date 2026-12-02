package com;

//Write a Java program to create a class Student with data members id and name and display student details.

public class Student {

	int sid;
	String sname;
	
	Student()
	{
		sid = 20;
		sname = "ABC";
	}
	
	public void m1()
	{
		Student s = new Student();
		System.out.println(s.sid);
		System.out.println(s.sname);
	}
	
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.m1();
	}
}
