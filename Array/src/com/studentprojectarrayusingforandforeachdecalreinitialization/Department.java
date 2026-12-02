package com.studentprojectarrayusingforandforeachdecalreinitialization;

public class Department {

	public static void main(String[] args) {
		
		College college = new College();
		Student [] stdArray =college.addStudent();
		
		for(Student s:stdArray)
		{
			System.out.println("Student Roll No : "+s.roll_No+"   "+"Student Name:"+s.name+"   "+"Student Address:"+s.address);
//			System.out.println("Student Roll No : "+s.roll_No);
//			System.out.println("Student Name:"+s.name);
//		    System.out.println("Student Address:"+s.address);
		}
	}
}
