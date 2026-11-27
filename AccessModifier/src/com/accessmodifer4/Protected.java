package com.accessmodifer4;

public class Protected {

	protected int i =100;
	protected String name = "Sakshi";
	
	protected Protected()
	{
		System.out.println("====Default Protected Constructor====");
	}
	
	protected void m1()
	{
		System.out.println("=== Protected M1 Method ====");
	}
	
	public static void main(String[] args) {
		Protected p = new Protected();
		p.m1();
		System.out.println(p.i);
		System.out.println(p.name);
	}
}
