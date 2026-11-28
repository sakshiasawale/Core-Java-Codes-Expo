package com.overloading;

public class Calculator {

	void m1(int i,int j)
	{
		int c= i + j;
		System.out.println("Additon is:"+c);
	}
	
	void m1(double k,float f)
	{
		double d = k -f;
		System.out.println("Additon is:"+d);
	}
	
	void m1(long g , int h)
	{
		long e = g * h;
		System.out.println("miltiplication is:"+ e);
	}
	
	void m1(float n,int m )
	{
		float s = m / n;
		System.out.println("Division is:"+s);
	}
	public static void main(String[] args) {
		Calculator c = new Calculator();
		c.m1(10, 20);
		c.m1(30.0, 20.0f);
		c.m1(3000l, 20);
		c.m1(90.0f, 90);
	}
}
