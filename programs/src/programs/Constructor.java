package programs;

public class Constructor {
    // Student()-constructor(special method used to initialize)
	//it is invoked at object creation
	//same name as class and no return type,the default return type is class
	
	private int sid;
	private String sname;
	private double gpa;
	//parametrized construct
	public Constructor(int id ,String name,double avg){
		sid=id;
		sname=name;
		gpa=avg;
		
	}
	
	public void getdetails() {
		System.out.println(sid+" "+sname+" "+gpa);
	}

	public static void main(String[] args) {
		Constructor c=new Constructor(101,"hiu",5.5);
		c.getdetails();
		
	}

}
