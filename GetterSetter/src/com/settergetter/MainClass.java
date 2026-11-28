package com.settergetter;

public class MainClass {

	public static void main(String[] args) {
		SetterGetter sg = new SetterGetter();
		sg.setId(10);
		sg.setName("Sakshi");
		sg.setFees(290000.0);
		sg.setFlag(true);
		sg.setGrade('A');
		sg.setMarks(90.90f);
		sg.setContact(1234567890);
		
		int i =sg.getID();
		System.out.println("Student Id:"+i);
		
		String s = sg.getName();
		System.out.println("Student Name:"+s);
		
		double d = sg.getFees();
		System.out.println("Student Fees:"+d);
		
		boolean b = sg.getFlag();
		System.out.println("Student Flag:"+b);
		
		char c = sg.getGrade();
		System.out.println("Student Char:"+c);
				
		float f = sg.getMarks();
		System.out.println("Student Marks:"+f);
		
		long l = sg.getContact();
		System.out.println("Student Contact:"+l);
	}
}
