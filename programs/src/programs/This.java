package programs;

public class This {
//this is a reference variable  refers to current object
		// TODO Auto-generated method stub
		private int sid;
		private String sname;
		private double gpa;
		//Parameterized construct
		public This(int sid ,String sname,double gpa){
			this.sid=sid;
			this.sname=sname;
			this.gpa=gpa;
			
		}
		
		public void getdetails() {
			System.out.println(sid+" "+sname+" "+gpa);
		}

		public static void main(String[] args) {
			This c=new This(101,"hiu",5.5);
			c.getdetails();
			
		}
	}

 
