package debug;

public class Logical {

	int a = 30;
	int b = 20;
	int c;
	
	public Logical m1()
	{
		Logical l = new Logical();
		System.out.println(l.a+" "+l.b+" "+l.c+" ");
		
		Logical l1 = new Logical();
		l1.a = 1000;
		l1.b = 500;
		l1.c = 800;
		System.out.println(l1.a+" "+l1.b+" "+l1.c);
		
		int a = 100;
		int b = 200;
		int c = 300;
		
		Logical l2 = new Logical();
		l2.a = b;
		l2.b = c;
		l2.c = a;
		System.out.println(l2.a+" "+b+" "+c);
		return l;
	}
	 public static void main(String[] args) {
		Logical l3 = new Logical();
		System.out.println(l3.a+" "+l3.b+" "+l3.c);
		Logical l4 = l3.m1();
		System.out.println(l4.a+" "+l4.b+" "+l4.c);
	}
}
