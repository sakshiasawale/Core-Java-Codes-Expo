package com.singleinheritance;

public class Son extends Father{

  String name = "Kashvi";
	
  public void displaySonDetails()
	{
		System.out.println("Son Name:"+""+name);
	}
  
  public static void main(String[] args) {
	Son s = new Son();
	s.displaySonDetails();
	s.displayFatherDetails();
	
	
}
}
