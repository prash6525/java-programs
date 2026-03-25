package programs;

public class Outers
{
  private int data=100;
  public void disp()
    {
	   class Inner
	    {
	      void msg()
	      {
	        System.out.println(data);
	      }
	    }
	   Inner i=new Inner();
	    i.msg();
	 }
	   public static void main(String[] args) {

		    Outers o=new Outers(); 
		    o.disp();
		
	}
	   }