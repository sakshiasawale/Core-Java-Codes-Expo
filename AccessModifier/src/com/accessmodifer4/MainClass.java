package com.accessmodifer4;

public class MainClass extends Protected {

	protected int j = 20;
	protected String add = "Pune";
	
	protected MainClass()
	{
		System.out.println("====Default MainClass Constructor====");
	}
	
	@Override
	protected void m1()
	{
		System.out.println("=== MainClass M1 Method ====");
	}
	
	public static void main(String[] args) {
		
		
		MainClass m = new MainClass();
	    System.out.println(m.i);
	    System.out.println(m.name);
	    m.m1();
	    System.out.println(m.j);
	    System.out.println(m.add);
	}
}
