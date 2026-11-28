package com.practice;

import java.util.Scanner;

//Accept two numbers and an operator (+, -, *, /). Perform the operation using switch and display the result.

public class Calculator {

	public static void main(String[] args) {
		
		
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter a First Number");
			int a = sc.nextInt();
			
			
			
			System.out.println("Enter a Oprator to perform(+,-,*,/,%)");
			char op = sc.next().charAt(0);
			
			System.out.println("Enter a Second Number");
			int b = sc.nextInt();
			
			
			switch(op)
			{
			case '+':
				System.out.println("Result:"+(a+b));
				break;
			
			case '-':
			
				System.out.println("Result:"+ (a-b));
				break;
				
			case '*':
				System.out.println("Result:"+ (a*b));
				break;
				
			case '/':
				System.out.println("Result:"+ (a/b));
				break;
				
			case '%':
				System.out.println("Result:"+ (a%b));
				break;
				
			
			}
}
}
