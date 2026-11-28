package com.heirarchicalinheritance;

public class Bus extends Vehicle {

	int seatingCapacity = 50;
	
	public void displayBus()
	{
		System.out.println("===Bus Method===");
		System.out.println("Bus Seating Capacity:"+seatingCapacity);
	}
}
