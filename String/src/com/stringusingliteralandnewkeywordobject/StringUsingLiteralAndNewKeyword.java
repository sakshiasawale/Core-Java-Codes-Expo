package com.stringusingliteralandnewkeywordobject;

public class StringUsingLiteralAndNewKeyword {

	
	public static void main(String[] args) {
		
		//String Using Literal
		System.out.println("----Using Literal-----");
		String s1 = "Hello";
		System.out.println(s1);
		
		System.out.println("----Using Concat -----");
		s1 = s1.concat("How Are You");
		System.out.println(s1);
		
		// String Using New Keyword
		System.out.println("----Using New Keyword-----");
		String s3 = new String("Hello");
		System.out.println(s3);
		
		System.out.println("----Using New Keyword-----");
		String s4 = new String("Welcome");
		System.out.println(s4);
	}
}
