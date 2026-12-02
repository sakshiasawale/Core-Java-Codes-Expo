
package com.statickeyword;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Student {

    int roll_no;//non-static variable
    String name;

    static String college_Name = "PCU";//static variable

    public static void dateForMatter() throws ParseException {//static method

        String inputDate = "20040329";

        SimpleDateFormat inputFormat =new SimpleDateFormat("yyyyMMdd");

        SimpleDateFormat outputFormat =new SimpleDateFormat("ddMMyyyy");

        Date date = inputFormat.parse(inputDate);

        String outputDate = outputFormat.format(date);

        System.out.println("Original Date: " + inputDate);
        System.out.println("After Convert Date: " + outputDate);
    }

    static//static block
    {
    	System.out.println("==== This is Static Block =====");
    }
    
    
    {//non-static block
    	System.out.println("==== This is Non-Static Block ====");
    	// static & non static both access
    	System.out.println(Student.college_Name);
    }
    
    public static void main(String[] args) throws ParseException {

        Student s = new Student();

        s.roll_no = 29;
        System.out.println(s.roll_no);

        s.name = "Sakshi";
        System.out.println(s.name);

        System.out.println(Student.college_Name);

        Student.dateForMatter();
    }
}
