package com.heirarchicalinheritance;

public class Mainclass {

	public static void main(String[] args) {
		System.out.println("====Main Method====");
		Bike b = new Bike();
		b.displayVehicle();
		b.displayBike();
		
		Car c = new Car();
		c.displayVehicle();
		c.displayCar();
		
		Bus bu = new Bus();
		bu.displayVehicle();
		bu.displayBus();
	}
}
