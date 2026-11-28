package com.overloading;

public class Restaurant {


	    void order(String pizza) {

	        int price = 200;

	        System.out.println("Pizza: " + pizza);
	        System.out.println("Price: ₹" + price);
	    }

	 
	    void order(String pizza, int quantity) {

	        int price = 200;
	        int total = price * quantity;

	        System.out.println("Pizza: " + pizza);
	        System.out.println("Quantity: " + quantity);
	        System.out.println("Total Price: ₹" + total);
	    }

	    
	    void order(String pizza, int quantity, boolean cheese) {

	        int price = 200;
	        int cheesePrice = 50;

	        int total = price * quantity;

	        if (cheese) {
	            total = total + (cheesePrice * quantity);
	        }

	        System.out.println("Pizza: " + pizza);
	        System.out.println("Quantity: " + quantity);
	        System.out.println("Extra Cheese: " + cheese);
	        System.out.println("Total Price: ₹" + total);
	    }
	}

