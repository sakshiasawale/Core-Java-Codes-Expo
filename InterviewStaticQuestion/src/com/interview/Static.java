package com.interview;

public class Static {

//	static int i = m1();
//	
//	private static int m1()
//	{
//		System.out.println("===M1 method ====");
//		return 29;
//	}
//	
//	static
//	{
//		System.out.println("===Block=====");
//	}
//	public static void main(String[] args) {
//		System.out.println("====Main=====");
//	}

	
//	static {
//		System.out.println("===Block=====");
//	}
//	static int i = m1();
//
//	private static int m1() {
//		System.out.println("===M1 method ====");
//		return 29;
//	}
//
//	public static void main(String[] args) {
//		System.out.println("====Main=====");
//		System.out.println(i);
//	}
	
	static {
		System.out.println("===Block=====");
	}
	static int i = 100;

	private static int m1() {
		System.out.println("===M1 method ====");
		return 29;
	}

	public static void main(String[] args) {
		System.out.println("====Main=====");
		System.out.println(i);
	}
}
