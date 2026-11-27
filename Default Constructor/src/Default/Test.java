package Default;

public class Test {
	
	
	int a ;
	String name;
	
	Test()
	{
		System.out.println("====Test Constructor=====");
		
	}

	public void m1()
	{
		System.out.println("======m1 Method======");
		int a = 1000;
		String name = "Abc";
		System.out.println(a);
		System.out.println(name);
		Test t = new Test();
		System.out.println(t.a);
		System.out.println(t.name);
	}
	
	
	public static void main(String[] args) {
		System.out.println("=====Default Constructor=====");
		Test t1 = new Test();
		t1.m1();
	}
	
	
}
