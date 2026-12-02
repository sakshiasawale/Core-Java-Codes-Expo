package com.tostring;


public class College {

	University university = new University();

	public void addStudent() {

		System.out.println("Single Student Details");
		Student s = new Student();

		s.roll_no = 10;
		s.name  = "Kashvi";
		s.address = "Pune";
		System.out.println(s);

		
//		university.displayStudent(s);

	}

	public void addAllStudent() {
		System.out.println("Multiple Student Details");
		AllStudent s1 = new AllStudent();

		s1.Sakshi.roll_no = 50;
		s1.Sakshi.name = "SAKSHI";
		s1.Sakshi.address = "Takave BK";

		s1.Tejaswini.roll_no = 20;
		s1.Tejaswini.name = "TEJASWINI";
		s1.Tejaswini.address = "Vadgoan";

		s1.Sauraksha.roll_no = 40;
		s1.Sauraksha.name = "SAURAKSHA";
		s1.Sauraksha.address = "Lonavala";

		System.out.println(s1);
//		university.addAllStudent(s1);

	}
}
