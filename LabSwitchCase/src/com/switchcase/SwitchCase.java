package com.switchcase;

import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {
		System.out.println("Welcome to Tejaswini HOMEDOALDS ");
		Scanner sc = new Scanner(System.in );
		System.out.println("==============================================");
		System.out.println("|                    Menu                    |");
		System.out.println("==============================================");
		System.out.println("|                1. PANNER BURGER            |");
		System.out.println("==============================================");
		System.out.println("|                2. BBQ BURGER               |");
		System.out.println("==============================================");
		System.out.println("|                3. FISH BURGER              |");
		System.out.println("==============================================");
		System.out.println("|                4. VEGGIE BURGER            |");
		System.out.println("==============================================");
		System.out.println("|                5. CHIKEN BURGER            |");
		System.out.println("==============================================");
		System.out.println("|                6. SPICY BURGER             |");
		System.out.println("==============================================");
		System.out.println("|                7. WESTERN BURGER           |");
		System.out.println("==============================================");
		System.out.println("|                8. CHEESE BURGER            |");
		System.out.println("==============================================");
		
		System.out.println("Please Enter Your Choice:");
		
		int num = sc.nextInt();
		
		switch(num)
		{
		case 1:
			System.out.println("You Have Selected PANNER BURGER");
			System.out.println("Prize is 220");
			break;
			
		case 2:
			System.out.println("You Have Selected BBQ BURGER ");
			System.out.println("Prize is 120");
			break;
			
		case 3:
			System.out.println("You Have Selected FISH BURGER ");
			System.out.println("Prize is 150");
			break;
			
		case 4:
			System.out.println("You Have Selected VEGGIE BURGER  ");
			System.out.println("Prize is 160");
			break;
			
		case 5:
			System.out.println("You Have Selected CHIKEN BURGER ");
			System.out.println("Prize is 220");
			break;
			
		case 6:
			System.out.println("You Have Selected SPICY BURGER ");
			System.out.println("Prize is 250");
			break;
			
		case 7:
			System.out.println("You Have Selected WESTERN BURGER ");
			System.out.println("Prize is 270");
			break;
			
		case 8:
			System.out.println("You Have Selected CHEESE BURGER ");
			System.out.println("Prize is 290");
			break;
			
		default :
			System.out.println("Invalid Input");
		}
		
	}
}
