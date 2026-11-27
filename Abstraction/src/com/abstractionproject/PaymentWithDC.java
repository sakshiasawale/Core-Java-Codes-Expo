package com.abstractionproject;

public class PaymentWithDC extends Payment {

	@Override
	public void makePayemnt() {
		System.out.println("=====Payment done with Debit Card=====");
	}

}
