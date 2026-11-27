package Default;

public class Logic {
	
	
	int id;
	String location;

	Logic()
	{
		System.out.println("Hiiiiiii");
	}
	
	public void m1()
	{
		int a = 100;
		String name = "ABC";
		System.out.println(a);
		System.out.println(name);
		
	}
	
	public static void main(String[] args) {
		System.out.println("=====Constructor Program=======");
		Logic l = new Logic();
		l.m1();
		
		System.out.println(l.id);
		System.out.println(l.location );
	}
}
