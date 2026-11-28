package com.practice;

import java.util.Scanner;

//Accept a grade (A, B, C, D, F) and display a message. A = "Excellent", B = "Good", C = "Average", D = "Poor", F = "Fail". 

public class Grade {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Chareacter:");
		char c = sc.next().charAt(0);
		
		
		
		switch(c)
		{
		case 'A':
			System.out.println("Excellent");
		    break;
		
		case 'B':
			System.out.println("Good");
			break;
			
		case 'C':
			System.out.println("Average");
			break;
			
		case 'D':
			System.out.println("Poor");
			break;
			
		case 'E':
			System.out.println("Fail");
			break;
			
		default:
			System.out.println("Inavlid Input");
		
		}
	}
	
}
