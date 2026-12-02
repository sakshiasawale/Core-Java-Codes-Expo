package com;

//Write a Java program to create a class Number to check whether a number is even or odd.

public class Number {
	
	int num ;

	Number()
	{
		num = 75;
	}
	
	public void m1()
	{
		if(num %2==0)
		{
			System.out.println("Number is even");
		}
		else 
		{
			System.out.println("Number is odd");
		}
		
	
		
	}
 
	public static void main(String[] args) {
		Number n = new Number();
		n.m1();
	}
}
