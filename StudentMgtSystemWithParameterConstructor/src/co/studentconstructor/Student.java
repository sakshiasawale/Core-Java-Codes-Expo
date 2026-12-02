package co.studentconstructor;

public class Student {

	int roll_no ;
	String name;
	String address;
	long contact;
	double marks;

	
	Student(int stdRoll_no,String stdName,String stdAddress,long stdContact,double stdMarks)
	{
		roll_no = stdRoll_no;
		name = stdName;
		address =stdAddress;
		contact = stdContact;
		marks = stdMarks;
	}
}
