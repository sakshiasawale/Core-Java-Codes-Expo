package com.thiskeyword;

public class Child extends ThisKeyword {

	int j = 29;
	String add = "Pune";

	public void m1() {
		System.out.println("==== This is m1 Method for Child Class =====");
		System.out.println(j);
		System.out.println(add);
		this.m3();
	}

	public void m2() {
		System.out.println("==== This is m2 Method for Child Class =====");
		super.m1();
		super.m2();
		this.m1();

	}

	public void m3() {
		System.out.println("==== This is m3 Method for Child Class =====");
	}

	public static void main(String[] args) {
		Child c = new Child();
		c.m2();

	}
}
