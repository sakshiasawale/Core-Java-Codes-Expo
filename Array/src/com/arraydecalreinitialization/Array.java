package com.arraydecalreinitialization;

public class Array {

	public static void main(String[] args) {
		
		int [] array_of_int = new int[3];
		
		array_of_int[0]= 20;
		array_of_int[1]=30;
		array_of_int[2]=40;
		 
		System.out.println(array_of_int[0]);
		System.out.println(array_of_int[1]);
		System.out.println(array_of_int[2]);
		
		int i = array_of_int[0];
		System.out.println(i);
		
		System.out.println(array_of_int.length);
		
		// 2 way
		
		double [] array_of_double = {0.0,0.1,0.2,0.3,0.4,0.5};
		System.out.println(array_of_double.length);
		
		System.out.println(array_of_double[2]);
		
		String [] array_of_string = {"Sakshi","Tejaswini","Sauraksha"};
		System.out.println(array_of_string.length);
		System.out.println(array_of_string[0]);
		
		String s = array_of_string[2];
		System.out.println(s);
	}
}
