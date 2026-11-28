package com.practice;

public class Number {

	public static void main(String[] args) {
		int num = 30;
		
		if (num % 3==0 &&  num % 5 != 0){
			
			System.out.println("Bizz");
		}
		else if (num % 5 == 0 && num % 3 != 0)
		{
			System.out.println("Fizz");
		}
		else if (num%3== 0 && num % 5==0)
		{
			System.out.println("BizzFizz");
		}
		else
		{
			System.out.println("NO One");
		}
	}
	
}
