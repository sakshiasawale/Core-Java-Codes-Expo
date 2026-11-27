package AllBlock;

public class AllBlockObject {

	static
	{
		AllBlockObject abo = new AllBlockObject();
		abo.m1();
		System.out.println("=====Static method======");
	}
	
	AllBlockObject()
	{
		System.out.println("=====Default Constructor====");
	}
	
	{
		System.out.println("====Non Static =====");
	}
	
	public void m1()
	{
		System.out.println("======M1 method====");
		AllBlockObject ab = new AllBlockObject();
	}
	
	public static void main(String[] args) {
		System.out.println("====main method====");
		AllBlockObject a = new AllBlockObject();
		a.m1();
	}
	
}
