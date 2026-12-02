package com.studentprojectarrayusingforandforeachdecalreinitialization;

public class College {


	public Student [] addStudent()
	{
		Student s = new Student(29,"Sakshi","Pune");
		Student s1 = new Student(13,"Sauraksha","Lonavala");
		Student s2 = new Student(07,"Tejaswini","Vadgoan");
		Student s3 = new Student(06,"Akshada","Takve");
		
		Student [] arrayOfStudent = {s,s1,s2,s3};
		
		return arrayOfStudent;
	}
}
