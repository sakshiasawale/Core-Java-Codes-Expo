package com.abstractionproject;

public class PaymentWithNetBanking extends Payment{

	@Override
	public void makePayemnt() {
		System.out.println("=====Payment done with Net Banking=====");
	}

}
