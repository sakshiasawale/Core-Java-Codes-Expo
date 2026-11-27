package Default;

public class Default {
	
	int id = 101;
	String name = "Abc";
	String address = "Pune";

	public void displayEmployeeDeatils()
	{
		
		Default d = new Default();
		System.out.println(d.id);
		System.out.println(d.name);
		System.out.println(d.address);
		
	}
	
	
	public static void main(String[] args) {
		System.out.println("====Degault Constructor");
		Default d1 = new Default();
		d1.displayEmployeeDeatils();
	}
}
