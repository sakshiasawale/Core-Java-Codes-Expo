package DemoClass;

public class ReturnT {

	public void m1()
	{
		System.out.println("====M1 Method=====");
	}
	
	public int m2()
	{
		System.out.println("=====M2 method====");
		return 10;
	}
	
	public String m3()
	{
		System.out.println("=====M3 method====");
		return "ABC";
	}
	
	public double m4()
	{
		System.out.println("=====M4 method====");
		return 100.67;
	}
	
	public char m5()
	{
		System.out.println("=====M5 method====");
		return 'A'; 
	}
	
	public boolean m6()
	{
		System.out.println("=====M6 method====");
		return true;
	}
	
	public Employee addEmployee()
	{
		Employee e = new Employee();
		e.eid = 70;
		e.ename = "Alfa";
		e.eadd = "Pune";
		return e;
	}
	
	public Customer addCustomer()
	{
		Customer c1 = new Customer();
		c1.cid = 20;
		c1.cname = "Abc";
		c1.contact = 1234567890;
		return c1;
	}
	
	public static void main(String[] args) {
		ReturnT r = new ReturnT();
		r.m1();
		
		Employee e = r.addEmployee();
		System.out.println("Employeee Details"+" "+e.eid+" "+e.ename+" "+e.eadd);
		
		Customer c1 = r.addCustomer();
		System.out.println("Customer Deytails :"+c1.cname+" "+c1.cname+" "+c1.contact);
		
		int i = r.m2();
		System.out.println(i);
		
		String s = r.m3();
		System.out.println(s);
		
		double d = r.m4();
		System.out.println(d);
		
		char c = r.m5();
		System.out.println(c);
		
		boolean flag = r.m6();
		System.out.println(flag);
		
		
	}
}
