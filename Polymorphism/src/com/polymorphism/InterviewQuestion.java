package com.polymorphism;

public class InterviewQuestion {

	public static void m1(Object o)
	{
		System.out.println("====Object M1 Method=====");
	}
	
	public static void m1(String s)
	{
		System.out.println("===String class M1 Method====");
	}
	
//	public static void m1(Integer i)
//	{
//		System.out.println("===Integer class M1 Method====");
//	}
	
	public static void main(String[] args) {
		m1(null);
		m1("Pqr");
		m1(90);
		
		Object o = new Object();
		m1(null);
		
	}
}
