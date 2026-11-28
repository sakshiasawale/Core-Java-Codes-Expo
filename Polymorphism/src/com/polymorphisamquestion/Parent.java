package com.polymorphisamquestion;

public class Parent {

	public void m1()
	{
		System.out.println("====Parent M1 Method======");
	}
	
	public void m2( String s)
	{
		System.out.println("====Parent M2 Method======");
	}
	
	public int m3()
	{
		System.out.println("====Parent M3 Method======");
		return 29;
	}
	
	public Parent m4()
	{
		System.out.println("====Parent M4 Method======");
		return new Parent();
	}
	
	protected void m5()
	{
		System.out.println("=====Parent M5 method====");
	}
	
	private void m6()
	{
		System.out.println("====Parent M6 method ====");
	}
	
	public static void m7()
	{
		System.out.println("====Parent Class Static Method=====");
	}
}
