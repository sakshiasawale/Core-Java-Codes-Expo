package AllBlock;

public class Student {

	public void displayPersonalDetails()
	{
		System.out.println("Name : Sizhuka");
		System.out.println("Age : 20");
		System.out.println("Blood : AB+");
		
	}
	
	public void displaySchoolDeatils()
	{
		System.out.println("Name : New English School");
		System.out.println("Location : Pune");
		System.out.println("Roll_No : 20");
	}
	
	public static void main(String[] args) {
		System.out.println("=====Student Deatils======");
		Student s = new Student();
		s.displayPersonalDetails();
		s.displaySchoolDeatils();
	}
}
