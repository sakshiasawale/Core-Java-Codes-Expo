package com.interfaceinterviewexample;

public class ClassY implements Interface2 {

	int x = 300;
	public static final int y = 400;
	
	@Override
	public void m1() {
		System.out.println("....Implemented m1 method");
	}

	@Override
	public void m2() {
		System.out.println("....Implemented m1 method");
	}
	
	public void m3()
	{
		System.out.println("....ClassY m3 method....");
	}

	public static void main(String[] args) {
		System.out.println(Interface2.x);
		System.out.println(y);
		System.out.println(Interface2.y);
		
		Interface2 i = new ClassY();
		i.m1();
		i.m2();
		System.out.println(Interface2.x);
		System.out.println(Interface2.y);
		
		ClassY y = new ClassY();
		y.m1();
		y.m2();
		y.m3();
		System.out.println(y.x);
		System.out.println(y.y);
	}
}
