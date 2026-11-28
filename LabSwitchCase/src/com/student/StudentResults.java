package com.student;

public class StudentResults {

	public static void main(String[] args) {
		StudentDetails sd = new StudentDetails();
		sd.setStudentDetails();
		float f=sd.calculatePercentage();
		char c=sd.grade();
		
		System.out.println("Student roll_no:"+sd.s.roll_no);
		System.out.println("Student name:"+sd.s.name);
		System.out.println("Persentage:"+ f + "%");
		System.out.println("Grade:"+c);
		
	}
}
