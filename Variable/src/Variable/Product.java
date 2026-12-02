package Variable;

class Product {

	int pid = 541;
	String name = "IPHONE18PROMAX";
	int prize = 974568000;

	public void displayProduct() {
		int id = 55;
		String name = "TV";
		int prize = 98665689;
		Product p = new Product();
		System.out.println("=====Product Method======");
		System.out.println(id);
		System.out.println(name);
		System.out.println(prize);
		System.out.println(p.pid);
		System.out.println(p.name);
		System.out.println(p.prize);
	}

	public void displayOrder() {
		int oid = 87;
		String custname = "Shinchan";
		String address = "London";
		System.out.println("======Order Method=====");
		System.out.println(oid);
		System.out.println(custname);
		System.out.println(address);
	}

	public static void main(String[] args) {
		System.out.println("Variables program");
		Product pro = new Product();
		pro.displayProduct();
		pro.displayOrder();
		System.out.println("=======Main Method======");
		System.out.println(pro.pid);
		System.out.println(pro.name);
		System.out.println(pro.prize);

	}

}