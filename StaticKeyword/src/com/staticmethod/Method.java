package com.staticmethod;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Method {

	public static void dateForMatter() throws ParseException
	{
		String inputDate = "20031213";
		
		SimpleDateFormat inpDateFormat = new SimpleDateFormat("yyyyMMDD");
		SimpleDateFormat outputFromat = new SimpleDateFormat("DDMMyyyy");
		
		Date date = inpDateFormat.parse(inputDate);
		String outputDate = outputFromat.format(date);
		
		System.out.println("Original Date:"+inputDate);
		System.out.println("After Convert Date:"+outputDate);
		
	}
	
	public static void main(String[] args) throws ParseException {
		Method m = new Method();   
		m.dateForMatter();
	}
}
