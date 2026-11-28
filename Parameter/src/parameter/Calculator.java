package parameter;



public class Calculator {

	
	
	public int add(int a,int b)
	{
		int addition = a+b;
		return addition;
	}
	
	public int sub(int c,int d)
	{
		int subtract = c-d;
		return subtract;
	}
	
	public int mul(int e ,int f)
	{
		int multiplication = e*f;
		return multiplication;
	}
	
	public int div (int g,int h)
	{
		int divide = g/h;
		return divide;
	}
	
	public static void main(String[] args) {
		Calculator c = new Calculator();
		int add = c.add(20, 40);
		System.out.println("Two numbers of addition"+" "+add);
		int sub = c.sub(50, 40);
		System.out.println("Two numbers of addition"+" "+sub);
		int mul = c.mul(39, 80);
		System.out.println("Two numbers of addition"+" "+mul);
		int div = c.div(50, 10);
		System.out.println("Two numbers of addition"+" "+div);
	}
}
