package com.student;

import java.util.Scanner;

public class StudentDetails {

	Student s = new Student();
	Scanner sc = new Scanner(System.in);
	
	public void setStudentDetails()
	{
		System.out.println("Enter a Roll No:");
		int roll_no = sc.nextInt();
		s.roll_no=roll_no;
		
		System.out.println("Enter a Name:");
		String name = sc.next();
		s.name=name;
		
		System.out.println("Enter a Maths Marks:");
		int maths = sc.nextInt();
		s.maths=maths;
		
		System.out.println("Enter a English Marks:");
		int english = sc.nextInt();
		s.english=english;
		
		System.out.println("Enter a Science Marks:");
		int science = sc.nextInt();
		s.science=science;
		
		System.out.println("Enter a Hindi Marks:");
		int hindi = sc.nextInt();
		s.hindi=hindi;
		
		System.out.println("Enter a Marathi Marks:");
		int marathi = sc.nextInt();
		s.marathi=marathi;
		
	}
	
	public float calculatePercentage()
	{
		float per = ((s.maths+s.english+s.science+s.hindi+s.marathi)/500f)*100;
		
		return per;
	}
	
	public char grade()
	{
		float per1 =calculatePercentage();
//		System.out.println("Percentage is ="+per1);
		if (per1>=90 && per1<100)
		{
			return 'A';
		}
		else if (per1<90 && per1>=80)
		{
			return 'B';
		}
		else if(per1>= 70 && per1< 80)
		{
			return 'C';
		}
		else if(per1< 70 && per1>= 60)
		{
			return 'D';
		}
		else if (per1>= 50 && per1< 60)
		{
			return 'E';
		}
		return 'F';		
	}
	
}
