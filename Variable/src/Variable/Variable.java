package Variable;

public class Variable {

	
	int a = 10;
	String name = "ABC";
	
	
	public void M1() 
	{
		int b = 20;
		String add = "Pune";
		System.out.println("b");
		System.out.println("add");
		
	}
	
	public void M2()
	{
		Variable v = new Variable();
		System.out.println(v.a);
		System.out.println(v.name);
	}
	
	public static void main(String[] args) {
		Variable v1 = new Variable();
		System.out.println(v1.a);
		System.out.println(v1.name);
		v1.M1();
		v1.M2();
	}
}
