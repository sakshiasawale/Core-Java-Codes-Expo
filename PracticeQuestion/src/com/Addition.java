package com;

//Write a Java program to create a class Addition to add two numbers.

public class Addition {

	int a;
	int b;
	int c;
	Addition()
	{
		a = 20;
		b = 30;
		
	}
	
 
	public void add()
	{
		
		c = a + b;
		System.out.println(c);
	}
	
	public static void main(String[] args) {
		Addition a = new Addition();
		a.add();
//	
	}
}
