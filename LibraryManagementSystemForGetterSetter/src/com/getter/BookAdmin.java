package com.getter;

public class BookAdmin {

	public static void main(String[] args) {
		
		AllBook all = new AllBook();
		
		all.Math.setBookid(10);
		int i = all.Math.getBookid();
		System.out.println("Book Id:"+i);
		
		all.Math.setBookname("Sakshi");
		String s= all.Math.getBookname();
		System.out.println("Book Name:"+s);
		
		all.Math.setAvailable(true);
		boolean b = all.Math.getAvailable();
		System.out.println("Book Available:"+b);
		
		all.Math.setPrice(80.00);
		double d =all.Math.getPrize();
		System.out.println("Book Price:"+d);
		
		all.English.setBookid(20);
		int i1 = all.English.getBookid();
		System.out.println("Book Id:"+i1);

		all.English.setBookname("Tejaswini");
		String s1 = all.English.getBookname();
		System.out.println("Book Name:"+s1);
		
		all.English.setAvailable(true);;
		boolean b1 = all.English.getAvailable();
		System.out.println("Book Available:"+b1);
		
		all.English.setPrice(90.0);;
		double d1 = all.English.getPrize();
		System.out.println("Book Price:"+d1);
		
		all.Marathi.setBookid(40);
		int i2 =all.Marathi.getBookid();
		System.out.println("Book Id"+i2);
		
		all.Marathi.setBookname("Sauraksha");
		String s2 = all.Marathi.getBookname();
		System.out.println("Book Name:"+s2);
		
		all.Marathi.setAvailable(true);
		boolean b2 = all.Marathi.getAvailable();
		System.out.println("Book Available:"+b2);
		
		all.Marathi.setPrice(70.0);
		double d2 = all.Marathi.getPrize();
		System.out.println("Book Price:"+d2);
		
		double dis1 = all.Math.discount();
		System.out.println("Discount price of Math:"+dis1);
		
		double dis2 = all.English.discount();
		System.out.println("Discount price of Englich:"+dis2);
		
		double dis3 = all.Marathi.discount();
		System.out.println("Discount price of Marathi:"+dis3);
		
		
		
//		System.out.println(d-dis1);
//		System.out.println(d1-dis2);
//		System.out.println(d2-dis3);
	}
}
