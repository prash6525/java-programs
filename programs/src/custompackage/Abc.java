package custompackage;

public class Abc {
  private int a;
  public Abc(int a)
  {
	  this.a=a;
  }
	  public void geta()
	  {
		  System.out.println(a);
	  }
  
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Abc c=new Abc(199);
c.geta();
	}

}
