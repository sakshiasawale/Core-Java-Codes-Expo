package com.accessmodifier3;

import com.accessmodifier2.Public;

public class MainClass {

	public static void main(String[] args) {
		System.out.println("Public Class");
		System.out.println("Public Variable");
		Public p = new Public();
		System.out.println(p.i);
		System.out.println(p.name);
		p.m1();
	}
}
