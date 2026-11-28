package com.overloading;

public class Bank {

	public void creatAccount()
	{
		System.out.println("==== This is Empty Account =====");
	}
	public void creatAccount(long adharNumber)
	{
		System.out.println("==== This is Saving Account =====");
	}
	public void creatAccount(String panNumber)
	{
		System.out.println("==== This is Current Account =====");
	}
	public void creatAccount(int mobileNumber,String firstPersonName,String secondPersonName)
	{
		System.out.println("==== This is Join Account =====");
	}
	
	public static void main(String[] args) {
		System.out.println("===== Main Method =====");
		Bank b = new Bank();
		b.creatAccount(953688999);
		b.creatAccount("FNNA2457");
		b.creatAccount(1234567890, "Sakshi", "Akshada");
	}
}
