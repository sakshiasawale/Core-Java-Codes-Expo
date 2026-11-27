package com.abstractionproject;

public abstract class Payment {

	public void startPayemnt()
	{
		System.out.println("====Payment Start=====");
	}
	
	public abstract void makePayemnt();
	
	public void completePayment()
	{
		System.out.println("=====Payment Complete=====");
	}
}
