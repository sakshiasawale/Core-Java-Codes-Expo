package com.staticblock;

public class Block {

	int date = 2913;
	String lname = "Sakshal";
	
	static 
	{
		System.out.println("==== Static Block =======");
		System.out.println("--------------------------");
		int rno = 13;
		String name = "Harshal";
		System.out.println(rno);
		System.out.println(name);
		
		System.out.println("---------------------------");
		
		Block b1 = new Block();
		System.out.println(b1.date);
		System.out.println(b1.lname);
	}
	
	{
		System.out.println("==== Non-Static Block =====");
		System.out.println("----------------------------");
		int rno = 29;
		String name = "Sakshi";
		System.out.println(rno);
		System.out.println(name);
		
		System.out.println("-----------------------------");
		
		System.out.println(date);
		System.out.println(lname);
		System.out.println("--------------------------------");
		
	}
	
	public static void main(String[] args) {
		Block b = new Block();
		
	}
}
