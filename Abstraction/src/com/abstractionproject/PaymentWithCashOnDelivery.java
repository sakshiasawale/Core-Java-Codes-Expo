package com.abstractionproject;

public class PaymentWithCashOnDelivery extends Payment{

	@Override
	public void makePayemnt() {
		System.out.println("=====Payment done with Cash On Delivery=====");
	}

	public static void main(String[] args) {
		Payment payment;
		
		payment = new PaymentWithUPI();
		System.out.println("======UPI Payment=====");
		payment.startPayemnt();
		payment.makePayemnt();
		payment.completePayment();
		System.out.println("----------------------");
		System.out.println();
		
		payment = new PaymentWithNetBanking();
		System.out.println("======Net Banking Payment=====");
		payment.startPayemnt();
		payment.makePayemnt();
		payment.completePayment();
		System.out.println("----------------------");
		System.out.println();
		
		payment = new PaymentWithCC();
		System.out.println("======Credit Card Payment=====");
		payment.startPayemnt();
		payment.makePayemnt();
		payment.completePayment();
		System.out.println("----------------------");
		System.out.println();
		
		payment = new PaymentWithDC();
		System.out.println("======Debit Card Payment=====");
		payment.startPayemnt();
		payment.makePayemnt();
		payment.completePayment();
		System.out.println("----------------------");
		System.out.println();
		
		payment = new PaymentWithCashOnDelivery();
		System.out.println("======Cash On Delivery Payment=====");
		payment.startPayemnt();
		payment.makePayemnt();
		payment.completePayment();
		System.out.println("----------------------");
		System.out.println();
	}
}
