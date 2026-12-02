
package com.superkeyword;

public class Child extends SuperKeyword{

	int j = 13 ;
	String add = "Pune";
	
	public void m1()
	{
		System.out.println("======This is m1 method child class ======");
	}
	
	public void m2()
	{
		super.m2();
		System.out.println("=====This is m2 method for Child Class====");
		System.out.println(i);
		System.out.println(name);
		super.m1();
		System.out.println(j);
		System.out.println(add);
		m1();
		
	}
	
	public static void main(String[] args) {
		Child c = new Child();
		
		c.m2();
		
		
	}
}
