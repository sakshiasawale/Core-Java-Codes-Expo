package com;

//Write a Java program to create a class Calculator to perform arithmetic operations.

public class Calculator {

	int a;
	int b;
	int c;
	
	Calculator()
	{
		a = 28;
		b= 30;
	}
	
	public void add()
	{
		int c = a + b;
		System.out.println("Addition is :"+c);
	}
	
	public void sub()
	{
		int c = a - b;
		System.out.println("Subtraction is :"+c);
	}
	
	public void mul()
	{
		int c = a * b;
		System.out.println("Multiplication is :"+c);
	}
	
	public void div()
	{
		int c = a / b;
		System.out.println("Division is :"+c);
	}
	
	public void mod()
	{
		int c = a % b;
		System.out.println("Moduls is :"+c);
	}
	
	public static void main(String[] args) {
		Calculator c = new Calculator();
		c.add();
		c.sub();
		c.mul();
		c.div();
		c.mod();
	}
	
}
