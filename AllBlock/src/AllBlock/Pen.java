package AllBlock;

public class Pen {

	public void displayProperty()
	{
		System.out.println("Color : Pink");
		System.out.println("Ink : red");
	}
	
	public void displayFeatures()
	{
		System.out.println("Writing");
	}
	public static void main(String[] args) {
		Pen p = new Pen();
		p.displayProperty();
		p.displayFeatures();
	}
}
