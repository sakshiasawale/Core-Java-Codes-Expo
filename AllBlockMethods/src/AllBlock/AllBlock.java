package AllBlock;

public class AllBlock {

	static {
		
		System.out.println("=====Static method====");
	}
	
	AllBlock()
	{
		System.out.println("======Default Constructor");
	}
	
	{
		System.out.println("=====Non Static======");
	}
	
	public void m1()
	{
		System.out.println("=====m1 method======");
	}
	
	public static void main(String[] args) {
		System.out.println("=====main method=====");
		AllBlock ab = new AllBlock();
		ab.m1();
	}
}
