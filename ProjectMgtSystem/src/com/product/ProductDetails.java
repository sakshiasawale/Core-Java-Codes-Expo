package com.product;

public class ProductDetails {

	public Product addProduct()
	{
		Product p = new Product();
		p.pid = 10;
		p.pname = "Laptop";
		p.price = 1234500;
		return p;
	}
	
	public Order addOrder()
	{
		Order o = new Order();
		o.oid = 211;
		o.oname = "Pizza";
		o.address = "Takve";
		return o;
	}
	
	public Customer addCustomer()
	{
		Customer c = new Customer();
		c.cid  = 20;
		c.cname = "Tejaswini";
		c.contact = 6789043210l;
		c.email = "tejaswiniadhav@gmail.com";
		return c;
	}
}
