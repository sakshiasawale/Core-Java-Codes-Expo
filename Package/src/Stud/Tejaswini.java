package Stud;

public class Tejaswini {

	public int id;
	public String name;
	public String add;
	
	public Tejaswini()
	{
		id = 30;
		name = "Tejaswini";
		add = "Vadgoan";
	}
	
	public void m3()
	{
		System.out.println("=====m2 method");
		Sakshi s = new Sakshi();
		System.out.println(s.id);
		System.out.println(s.name);
		System.out.println(s.add);
		s.m2();
	}
}
