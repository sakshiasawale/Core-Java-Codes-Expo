package com.typecasting;

public class Explicit {

	public static void main(String[] args) {
		
		double d = 120.0;
		float f = (float)d;
		long l = (long)f;
		int i = (int)l;
		short s = (short)i;
		byte b = (byte)s;
		
		int i2 = 99;
		char c = (char)i2;
		
		System.out.println(d);
		System.out.println(f);
		System.out.println(l);
		System.out.println(i);
		System.out.println(s);
		System.out.println(b);
		System.out.println(i2);
		System.out.println(c);
		
	}
}
