package studentmgtsystem;

public class University {

	public static void main(String[] args) {
		College c = new College();
		Student s= c.addStudent();
		System.out.println(s.sid+" "+s.name+" "+s.add);
		
		AllStudent all = c.addAllStudent();
		System.out.println(all.tejaswini.sid+" "+all.tejaswini.name+" "+all.tejaswini.add);
		System.out.println(all.sauraksha.sid+" "+all.sauraksha.name+" "+all.sauraksha.add);
		System.out.println(all.akshada.sid+" "+all.akshada.name+" "+all.akshada.add);
		System.out.println(all.Sanavi.sid+" "+all.Sanavi.name+" "+all.Sanavi.add);
	}
}
