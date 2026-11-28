package parameter;

public class Parameter {

	public void m1()
	{
		System.out.println("Without Parameter");
	}
	
	public void m2(int i)
	{
		System.out.println("Single Parameter");
		System.out.println(i);
	}
	
	public void m3(String s,boolean flag)
	{
		System.out.println("Two parameter");
		System.out.println(s+" "+flag);
	}
	
	public void m4(char c,byte b,double d)
	{
		System.out.println("Three Parameter");
		System.out.println(c+" "+b+" "+d);
	}
	
	public void m5(String s2,float f,short s1,int i)
	{
		System.out.println("Four Parameter");
		System.out.println(s2+" "+f+" "+s1+" "+i);
	}
	
	public void displayStudent(Student  std)
	{
		System.out.println(std.roll_no+" "+std.name+" "+std.address);
	}
	
	public void displayStudentandCollegeDetails(Student s,College c)
	{
		System.out.println(s.roll_no+" "+s.name+" "+s.address);
		System.out.println(c.college_id+" "+c.name+" "+c.address);
	}
	
	public static void main(String[] args) {
		Parameter p = new Parameter();
		p.m1();
		p.m2(20);
		p.m3("abc", true);
		byte b = 123;
		p.m4('A', b, 124.0);
		short s = 1000;
		p.m5("PQR", 124.0f, s, 90);
		
		Student s3 = new Student();
		s3.roll_no=20;
		s3.name ="Sakshi";
		s3.address="Pune";
		
		p.displayStudent(s3);
		
		College c = new College();
		c.college_id= 211;
		c.name="PCU";
		c.address="Sate";
		
		p.displayStudentandCollegeDetails(s3, c);
		
	}
}
