package com.overriding;

public class Child extends Parent {

	@Override
	public void m1() {
		System.out.println("====This is Overrided Method=====");
	}
	
	
	public void m3()
	{
		System.out.println("====This is Child Class M3 Method====");
	}
	public static void main(String[] args) {
		Parent p = new Parent();
		System.out.println("***********Parent Class Object ***********");
		p.m1();
		p.m2();
		
		Parent p1 = new Child();
		System.out.println("*********** Parent Child class Mix Object ***********");
		p1.m1();
		p1.m2();
		
		Child c = new Child();
		System.out.println("*********** Child class Object ***********");
		c.m1();
		c.m2();
		c.m3();
	}
}
