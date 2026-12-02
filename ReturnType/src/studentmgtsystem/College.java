package studentmgtsystem;

public class College {
	
	public Student addStudent()
	{
	Student s = new Student();
	s.sid = 100;
	s.name ="Sakshi";
	s.add ="Pune";
	return s;
	}
	
	
	public AllStudent addAllStudent()
	{
		AllStudent all = new AllStudent();
		all.tejaswini.sid = 20;
		all.tejaswini.name = "TEJASWINI";
		all.tejaswini.add = "Vadgoan";
		
		
		all.sauraksha.sid = 30;
		all.sauraksha.name = "SAURAKSHA";
		all.sauraksha.add = "Lonavala";
		
		all.akshada.sid = 50;
		all.akshada.name = "AKSHADA";
		all.akshada.add ="Takve Bk";
		
		all.Sanavi.sid = 60;
		all.Sanavi.name = "SANAVI";
		all.Sanavi.add = "Pawna";
		
		return all;
	}
	
	

}
