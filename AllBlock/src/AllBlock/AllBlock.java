package AllBlock;



public class AllBlock {

	public void M1()
	{
		System.out.println("====This is my M1 Method ====");
		
	}
	
	
	public void M2() 
	{
		
		System.out.println("====M2 Method=====");
	}
	
public static void main(String[] args) {
	System.out.println("===This is AllBlock Program=====");
	AllBlock ab = new AllBlock();
	ab.M1();
	ab.M2();
}
}
