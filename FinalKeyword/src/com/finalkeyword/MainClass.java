package com.finalkeyword;

public class MainClass {

	final int x ;
	
	public MainClass()
	{
		x = 2913;
		
	}
	
	
	
	public void m1(final int i,final String name)
	{
//		System.out.println(i + " "+name);
		System.out.println("=====Both======");
		System.out.println(i);
		System.out.println(name);
	}
	public static void main(String[] args) {
		
		Final f = new Final();
		System.out.println(f.i);
		System.out.println(f.name);
		f.m1();
		f.m2();
		
		MainClass m = new MainClass();
		System.out.println(m.x);
		m.m1(13, "Harshal");
	}
}
