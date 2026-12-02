package com;

//Write a Java program to create a class Number to check whether a number is prime.

public class Prime {

	int num;
	
	Prime()
	{
		num = 13;
	}
	
	public void m1()
	{
		if (num <= 1)
		{
			System.out.println("Number is not prime");
		}
		else
			
		{
			for (int i =2;i<num;i++ )
			{
				if (num % 2 ==0)
				{
					System.out.println("Number is not prime ");
					break;
				}
				else
				{
					System.out.println("Number is prime");
					break;
				}
				
			}
			
		}
	
	}
	
	public static void main(String[] args) {
		Prime p = new Prime();
		p.m1();
	}
}
