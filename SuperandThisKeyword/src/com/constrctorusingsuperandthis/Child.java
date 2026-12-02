package com.constrctorusingsuperandthis;

public class Child extends Constructor {

	Child()
	{
		this(12000.0,'A',true);
		System.out.println("===== This is Child class Default constructor ======");
	}
	
	Child(int i)
	{
		this("ABC",90.9f);
		System.out.println("===== This is Child class One parameter constructor ======");
	}
	
	Child(String name,float mark)
	{
		super(100);
		System.out.println("===== This is Child class Two parameter constructor ======");
	}
	
	Child(double fee,char grade,boolean flag)
	{
		this(10);
		System.out.println("===== This is Child class three parameter  constructor ======");
	}
	
	public static void main(String[] args) {
		Child c = new Child();
	}
}
