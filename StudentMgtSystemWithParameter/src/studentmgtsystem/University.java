package studentmgtsystem;

public class University {

	public void displayStudent(Student s)
	{
		System.out.println(s.roll_no+" "+s.name+" "+s.address);
	}
	
	public void addAllStudent(AllStudent std)
	{
		System.out.println(std.Sakshi.roll_no+" "+std.Sakshi.name+" "+std.Sakshi.address);
		System.out.println(std.Tejaswini.roll_no+" "+std.Tejaswini.name+" "+std.Tejaswini.address);
		System.out.println(std.Sauraksha.roll_no+" "+std.Sauraksha.name+" "+std.Sauraksha.address);
	} 
	
	public static void main(String[] args) {
		College c = new College();
		c.addStudent();
		c.addAllStudent();
	}
}
