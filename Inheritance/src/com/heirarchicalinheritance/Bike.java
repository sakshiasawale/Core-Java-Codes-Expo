package com.heirarchicalinheritance;

public class Bike extends Vehicle{

	boolean hasGear = true;
	
	public void displayBike()
	{
		System.out.println("===Bike Method===");
		System.out.println("Bike Gear:"+hasGear);
	}
}
