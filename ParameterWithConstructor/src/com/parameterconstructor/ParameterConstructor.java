package com.parameterconstructor;

public class ParameterConstructor {

	ParameterConstructor()
	{
		System.out.println("Default Constructor");
	}
	
	ParameterConstructor(int i)
	{
		System.out.println("Single Parameter Constructor");
		System.out.println(i);
	}
	
	ParameterConstructor(char c,String s)
	{
		System.out.println("Two Parameter Constructor");
		System.out.println(c+" "+s);
	}
	
	ParameterConstructor(double d,int i,Boolean flag)
	{
		System.out.println("Three Parameter Constructor");
		System.out.println(d+" "+i+" "+flag);
	}
	
	ParameterConstructor(double d,int i,Boolean flag,char c)
	{
		System.out.println("Four Parameter Constructor");
		System.out.println(d+" "+i+" "+flag+" "+c);
	}
	
	public static void main(String[] args) {
		ParameterConstructor pc = new ParameterConstructor();
		ParameterConstructor pc1 = new ParameterConstructor(10);
		ParameterConstructor pc2 = new ParameterConstructor('A',"ABC");
		ParameterConstructor pc3 = new ParameterConstructor(10.10,10,true);
		ParameterConstructor pc4 = new ParameterConstructor(20.0,90,false,'S');
	}
}
