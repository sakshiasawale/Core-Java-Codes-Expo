package com.interfaceexample;

public class ClassX implements InterfaceI {

	@Override
	public void m1() {
		System.out.println("......This Implemented m1 Method For ClassX.....");
	}

	@Override
	public void m2() {
		System.out.println("......This Implemented m2 Method For ClassX.....");
	}
	
	public void m3()
	{
		System.out.println("....This is ClassX m3 method for implemented...");
	}

	public static void main(String[] args) {

		InterfaceI i = new ClassX();
		i.m1();
		i.m2();
		System.out.println(InterfaceI.x);
		System.out.println(InterfaceI.y);
		
		System.out.println(".... Implemented ClassX object.....");
		ClassX x = new ClassX();
		x.m1();
		x.m2();
		x.m3();
		System.out.println(x.x);
		System.out.println(x.y);
	}
}
