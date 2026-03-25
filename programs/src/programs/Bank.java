package programs;

public   class Bank extends Atm
{
	int cashback;
	
	public Bank(double intrate,int cashback)
	{
		super(intrate);
		this.cashback=cashback;
	}
	void withdraw()
	{
		System.out.println("withdraw sucess");
		System.out.println("congrat cashback"+cashback);
	}
    void deposit() {
    	System.out.println("deposit sucess");
    	System.out.println("congo intrest is"+intrate);
    }
    
    @Override
    void disp()
    {
    	System.out.println(" iam bank");
    }
    
    public static void main(String[] args) {
		Atm a =new Bank(8,5);//upcasting
		a.withdraw();
		a.deposit();
		a.disp();
	}
}
