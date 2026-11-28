package com.overloading;

public class Test {


	    public static void main(String[] args) {

	        Restaurant r = new Restaurant();

	        r.order("Margherita");

	        System.out.println("----------------");

	        r.order("Farmhouse", 2);

	        System.out.println("----------------");

	        r.order("Cheese Burst", 3, true);
	    }
	}

