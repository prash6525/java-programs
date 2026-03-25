package programs;

public abstract class Atm 
{
	abstract void withdraw();
	abstract void deposit();
	double intrate;
	public Atm(double intrate)
	{
		this.intrate=intrate;
	}
	 void disp()
	 {
		 System.out.println("iam atm");
	 }

}
