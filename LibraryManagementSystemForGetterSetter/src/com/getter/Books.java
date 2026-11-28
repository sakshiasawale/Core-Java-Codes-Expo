package com.getter;

public class Books {

	private int book_id;
	private String book_Name;
	private boolean book_available;
	private double price;
	
	public int getBookid()
	{
		return book_id;
	}
	
	public String getBookname()
	{
		return book_Name;
	}
	
	public boolean getAvailable()
	{
		return book_available;
	}
	
	public double getPrize()
	{
		return price;
	}
	
	public void setBookid(int Bookid)
	{
		book_id = Bookid;
	}
	
	public void setBookname(String Bookname)
	{
		book_Name = Bookname;
	}
	
	public void setAvailable(boolean Available)
	{
		book_available = Available;
	}
	
	public void setPrice(double Price)
	{
		price = Price;
	}
	
	public double discount() 
	{
		double dis = price /100*5;
		System.out.println("Actual value:"+dis);
		double price1 = price - dis;
		return price1;
	}
}
