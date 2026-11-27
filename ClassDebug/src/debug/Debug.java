package debug;

public class Debug {

	int i = 10;
	int j ;
	
	public Debug m1()
	{
		Debug d = new Debug();
		d.i = 100;
		d.j = 200;
		d.i = 1000;
		Debug d1 = new Debug();
		d1.i = 80;
		return d1;
		
	}
	public static void main(String[] args) {
		Debug d2 = new Debug();
		System.out.println(d2.i+d2.j);
		Debug d3 = d2.m1();
		System.out.println(d3.i+d3.j);
	}
}
