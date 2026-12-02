package com;

//Write a Java program to create a class Circle to calculate its area and circumference.

public class Circle {

	int r;
	float pi;
	
	Circle()
	{
		r = 7;
		pi = 3.14f;
	}
	
	public void area()
	{
		Circle c = new Circle();
		float area = pi*r*c.r*c.r;
		System.out.println("Circle area :"+area);
	}
	
	public void circumference()
	{
		Circle c2 = new Circle();
		float circumference = 2*pi*r;
		System.out.println("Circle circumference :"+circumference);
	}
	
	public static void main(String[] args) {
		Circle c1 = new Circle();
		c1.area();
		c1.circumference();
	}
}
