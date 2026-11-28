package com.heirarchicalinheritance;

public class Car extends Vehicle {

	int doors = 4;
	
	public void displayCar()
	{
		System.out.println("====Car Method====");
		System.out.println("Car Doors:"+doors);
	}
}
