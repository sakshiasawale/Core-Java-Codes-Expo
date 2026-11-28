package com.polymorphismtask;

public class Test {

	public static void main(String[] args) {
		
		A a = new B();
		System.out.println("=====Mix Object A & B class=====");
		a.m1();
		a.m2();
		a.m3();
		System.out.println("-------------------------------");
		System.out.println("");
		
		A b = new C();
		System.out.println("=====Mix Object A & C class======");
		b.m1();
		b.m2();
		b.m3();
		System.out.println("-------------------------------");
		System.out.println("");
		
		B c = new C();
		System.out.println("=====Mix Object B & C class=====");
		c.m1();
		c.m2();
		c.m3();
		c.m4();
		c.m5();
		System.out.println("-------------------------------");
		System.out.println("");
		
		C c1 = new C();
		System.out.println("=====C class Object=====");
		c1.m1();
		c1.m2();
		c1.m3();
		c1.m4();
		c1.m5();
		c1.m6();
		c1.m7();
		System.out.println("-------------------------------");
		System.out.println("");
	}
}
