package com.polymorphisamquestion;

public class Child  extends Parent{

	@Override
	public void m1() {
		System.out.println("====Parent Override M1 Method=====");
	}
	
	@Override
	public void m2(String s) {
		//in parameter can not be change(Parameter must be same)
		System.out.println("====Parent Override M2 Method=====");
	}
	
	@Override
	public int m3() {
		//in return type only body can change (Return type also same)
		System.out.println("====Parent Override M3 Method=====");
		return 13;
	}
	
	@Override
	public Parent m4() {
		System.out.println("====Parent Override M4 Method=====");
		//Coverient return type that reason return type can be change
		return new Child();
	}
	
	@Override
	public void m5() {
		//in override method access modifier always same or greater
		//public > protected > default > private
		System.out.println("====Parent Override M5 Method=====");
	}
	
	public static void m7()
	{
		System.out.println("====Child static M7 Method=====");
	}
	
	public static void main(String[] args) {
		// proof static method not override then create mix object
		Parent p = new Child();
		p.m7();
		System.out.println("");
		
		// only parent static method call then only parent class and method name
	    Parent.m7();
	    System.out.println("");
		
		// only Child static method call then only child class and method name
		Child.m7();
		System.out.println("");
		
		//when we create mix object then priority override method call
		p.m1();
		p.m2("abc");
		p.m3();
		p.m4();
		p.m5();
		p.m7();
		System.out.println("");
		
		Parent p1 = new Parent();
		p1.m1();
		p1.m2("pqr");
		p1.m3();
		p1.m4();
		p1.m5();
		p1.m7();
		System.out.println("");
		
		Child c = new Child();
		c.m1();
		c.m2("abc");
		c.m3();
		c.m4();
		c.m5();
		c.m7();
	}
}
