package com.settergetter;

public class SetterGetter {

	private int id;
	private String name;
	private double fees;
	private boolean flag;
	private char grade;
	private float marks;
	private long contact;
	
	public int getID()
	{
		return id;
	}
	
	public String getName()
	{
		return name;
	}
	
	public double getFees()
	{
		return fees;
	}
	
	public boolean getFlag()
	{
		return flag;
	}
	
	public char getGrade()
	{
		return grade;
	}
	
	public float getMarks()
	{
		return marks;
	}
	
	public long getContact()
	{
		return contact;
	}
	
	public void setId(int Id)
	{
		id = Id;
	}
	
	public void setName(String Name)
	{
		name = Name;
	}
	
	public void setFees(double Fees)
	{
		fees = Fees;
	}
	
	public void setFlag(boolean Flag)
	{
		flag = Flag;
	}
	
	public void setGrade(char Grade)
	{
		grade = Grade;
	}
	
	public void setMarks(float Marks)
	{
		marks = Marks;
	}
	
	public void setContact(long Contact)
	{
		contact = Contact;
	}
}
