package programs;

public class Super {
// Super refers to immediate parent class-can variables,methods,constructer
	private int eid;
	private String ename;
	private double basic;
	private static String org="google";
	
	public double getbasic()
	{
		return basic;
	}
	

	public Super(int eid, String ename, double basic) {
 
		this.eid = eid;
		this.ename = ename;
		this.basic = basic;
	}

	public void disp() {
		System.out.println(eid+" "+ename+" "+basic+" "+org);
	}
     
	public void calSalary() {
		int da=42;
		int hra=30;
		int ta=8;
		double salary =basic+basic*(da+hra+ta)/100;
		System.out.println("toatal salary: "+salary);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Super s=new Super(1,"prashanth",5000);
		s.disp();
		s.calSalary();
		
	}

}
