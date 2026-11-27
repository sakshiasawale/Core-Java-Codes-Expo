package com.accsessmodifier1;

class Default {

	int i;
	String name;

	Default() {
		System.out.println("Default Class");
		System.out.println("Default Constructor");
		System.out.println("Default Variables");
		i = 40;
		name = "Sakshi";
	}

	void m1() {
		System.out.println("Default m1 method");
	}

	public static void main(String[] args) {
		Default d = new Default();
		System.out.println(d.i);
		System.out.println(d.name);
		d.m1();

	}

}
