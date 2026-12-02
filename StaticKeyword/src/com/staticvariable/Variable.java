package com.staticvariable;

public class Variable {

	int id;
	String name;
	static String college_name = "BLC";
	
	public static void main(String[] args) {
		
		Variable v = new Variable();
		v.id = 13;
		v.name = "Harshal";
		System.out.println(v.id);
		System.out.println(v.name);
		System.out.println(Variable.college_name);
	}
	
}
