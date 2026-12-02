package com;

public class Palindrome {

//	public static void main(String[] args) {
//			int num = 121;
//			int original = num;
//			int rev = 0;
//			
//			while (num > 0)
//			{
//				int rem = num % 10;
//				rev = rev * 10 + rem;
//				num = num /10;
//			}
//			
//			System.out.println("Reverse :"+rev);
//			
//			if(original==rev)
//
//			{
//
//			System.out.println("Palindrome number");
//		}
//
//			else 
//			{
//				System.out.println("Not a Palindrome");
//			}
//}

	public static void main(String[] args) {
		String name = "madam";
		String rev = "";

		for (int i = name.length() - 1; i >= 0; i--) {
			rev = rev + name.charAt(i);
		}

		System.out.println("Reverse: " + rev);

		if (name.equals(rev)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}

	}
}
