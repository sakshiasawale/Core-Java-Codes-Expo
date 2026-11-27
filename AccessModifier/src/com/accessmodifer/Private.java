package com.accessmodifer;

public class Private {

	private int i;
	private String name;

	private Private() {
		System.out.println("Private Constructor");
		System.out.println("Private Variables");
		i = 100;

		name = "Sakshi";
	}

	private void m1() {
		System.out.println("Private Modifier m1 Method");
	}

	public static void main(String[] args) {
		Private p = new Private();
		System.out.println(p.i);
		p.i = 2000;
		System.out.println(p.i);
		System.out.println(p.name);
		p.m1();
	}

}
