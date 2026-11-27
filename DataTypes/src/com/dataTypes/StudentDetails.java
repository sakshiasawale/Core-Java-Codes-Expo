package com.dataTypes;

public class StudentDetails {

	
	int sid;
	String name;
	long contact_no;
	float percentage;
	int fees;
	byte age;
	char grade;
	
	
	StudentDetails()
	{
		sid = 100;
		name = "ABC";
		contact_no = 1234567890l;
		percentage = 95.0f;
		fees = 20000;
		age = 22;
//		grade = 'A';
		
	}
	
	public void showDisplayStudentsDetails()
	{
		StudentDetails s = new StudentDetails();
		
		if (percentage>=90)
		{
			System.out.println("Grade is A");
			grade = 'A';
		}
		else if (percentage<=90 && percentage>=50)
		{
			System.out.println("Grade is B");
			grade = 'B';
		}
		else if(percentage<50 && percentage>=30)
		{
			System.out.println("Grade is C");
			grade = 'C';
		}
		else 
		{
			System.out.println("Grade id D");
			grade = 'D';
		}
		
		System.out.println("Student Sid number is"+" "+":"+s.sid);
		System.out.println("Student name is"+" "+":"+s.name);
		System.out.println("Student contact  number is"+" "+":"+s.contact_no);
     	System.out.println("Student percentage is"+" "+":"+s.percentage);
		System.out.println("Student fees"+" "+":"+s.fees);
		System.out.println("Student age is"+" "+":"+s.age);
		System.out.println("Student grade is"+" "+":"+grade);
		
//		System.out.println(s.sid+" "+s.name+" "+s.contact_no+" "+s.percentage+" "+s.fees+" "+s.age);
//		if(grade =='A') {
//			System.out.println("Excellent");
//		}
//		else {
//			System.out.println("Poor");
//		}
		
		
	}
	
	
	
	public static void main(String[] args) {
		StudentDetails s1 = new StudentDetails();
		s1.showDisplayStudentsDetails();
	}
}
