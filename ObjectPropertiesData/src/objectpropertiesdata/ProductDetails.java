package objectpropertiesdata;

public class ProductDetails {

	public static void main(String[] args) {
		Product product = new Product();
		product.pid=10;
		product.pname="Abc";
		
		product.order.oid=20;
		product.order.oname="pqr";
		
		product.order.customer.cid=30;
		product.order.customer.cname="xyz";
		product.order.customer.add="Pune";
		
		
		System.out.println("Product Info:"+"pid:"+product.pid+" "+"pname:"+product.pname);
//		System.out.println(product.pname);
		
		System.out.println("Order Info:"+"oid:"+product.order.oid+" "+"oname:"+product.order.oname);
//		System.out.println(product.order.oname);
		
		System.out.println("Customer info:"+"cid:"+product.order.customer.cid+" "+"cname:"+product.order.customer.cname+" "+"add:"+product.order.customer.add);
//		System.out.println(product.order.customer.cname);
//		System.out.println(product.order.customer.add);
	}
	
}
