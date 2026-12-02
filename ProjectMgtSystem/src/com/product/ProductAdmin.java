package com.product;

public class ProductAdmin {

	public static void main(String[] args) {
		ProductDetails pd = new ProductDetails();
		Product p = pd.addProduct();
		System.out.println("Product Details :"+p.pid+" "+p.pname+" "+p.price);
		
		Order o = pd.addOrder();
		System.out.println("Order Details :"+o.oid+" "+o.oname+" "+o.address);
		
		Customer c = pd.addCustomer();
		System.out.println("Customer Details :"+c.cid+" "+c.cname+" "+c.contact+" "+c.email);
	}
}
