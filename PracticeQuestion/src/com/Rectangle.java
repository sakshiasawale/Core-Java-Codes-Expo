package com;


//Write a Java program to create a class Rectangle to calculate the area and perimeter.

public class Rectangle {

	int l;
	float b;
	
	Rectangle()
	{
		l = 5;
		b = 3.2f;
	}
	
	public void area()
	{
		Rectangle r = new Rectangle();
		
		float area = l*b ;
		System.out.println("Rectangle area :"+area);
	}
	
	public void perimeter()
	{
        Rectangle r1 = new Rectangle();
		float perimeter = 4*l*b ;
		System.out.println("Rectangle perimeter: "+perimeter);
		
	}
	
	public static void main(String[] args) {
		Rectangle r2 = new Rectangle();
		r2.perimeter();
		r2.area();
	    
	}
}
