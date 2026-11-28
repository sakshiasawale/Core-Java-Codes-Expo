package Stud;

public class Sakshi {

	public int id;
	public String name;
	public String add;
	
	public Sakshi()
	{
		id = 20;
		name = "Sakshi";
		add = "Takave BK";
	}
	
	public void m2()
	{
		System.out.println("=====m2 method");
		Sauraksha s = new Sauraksha();
		System.out.println(s.id);
		System.out.println(s.name);
		System.out.println(s.add);
		s.m1();
	}

}
