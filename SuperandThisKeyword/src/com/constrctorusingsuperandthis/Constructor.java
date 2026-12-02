package com.constrctorusingsuperandthis;

public class Constructor {
	
	Constructor()
	{
		this("PQR",80.0f);
		System.out.println("===== This is Parent class Default constructor ======");
	}
	
	Constructor(int i)
	{
		this();
		System.out.println("===== This is Parent class One parameter constructor ======");
	}
	
	Constructor(String name,float mark)
	{
		this(80000.0,'B',true);
		System.out.println("===== This is Parent class Two parameter constructor ======");
	}
	
	Constructor(double fee,char grade,boolean flag)
	{
		System.out.println("===== This is Parent class three parameter  constructor ======");
	}

}
