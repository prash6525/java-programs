package programs;

public class Student {

	int sid;
	String sname;
	double gpa;
	static String university="stanford";
	
void setStudent(int id,String name,double avg) {
	sid=id;
	sname=name;
	gpa=avg;
}

void getStudent() {
	System.out.println(sid+" "+sname+" "+gpa);
}
	
	public static void main(String[] args) {
		Student  s=new Student();
		s.setStudent(123,"uii",5.5);
		s.getStudent();
	}

}
