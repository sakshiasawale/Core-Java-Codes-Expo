package AllBlock;

public class Employee {

	public void displayEmployeeDetails() {
		System.out.println("Name : Sakshi ");
		System.out.println("Age : 22");
		System.out.println("Mobile : 1234567890");
	}

	public void displayCompanyDetails() {
		System.out.println("Name : Capjemini");
		System.out.println("Location : Pune");

	}

	public static void main(String[] args) {
		Employee e = new Employee();
		e.displayEmployeeDetails();
		e.displayCompanyDetails();
	}
}
