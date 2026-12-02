package com.typecasting;

public class Implicit {

	public static void main(String[] args) {
		
		int i = 20;
		double d = i;
		System.out.println(i);
		System.out.println(d);
		
		
		char c = 'A';
		int i1 = c;
		
		System.out.println(c);
		System.out.println(i1);
		
		
		byte b = 127;
		short s = b;
		System.out.println(b);
		System.out.println(s);
		
	   byte b1 = 29;
	   short s1 = b1;
	   int i2 = s1;
	   long l = i2;
	   float f = l;
	   double d1 = f;
	   
	   System.out.println(b1);
	   System.out.println(s1);
	   System.out.println(i2);
	   System.out.println(l);
	   System.out.println(f);
	   System.out.println(d1);
	}
}
