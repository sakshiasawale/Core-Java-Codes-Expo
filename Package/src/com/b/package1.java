package com.b;
import com.a.Package;

public class package1 {

	public static void main(String[] args) {
		System.out.println("===main method===");
		Package p = new Package();
		p.m1();
		System.out.println(p.a);
		System.out.println(p.name);
		System.out.println(p.add);
		System.out.println(p.prize);
	}
}
