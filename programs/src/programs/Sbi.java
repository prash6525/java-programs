package programs;

public class Sbi implements RBI {
	public void withdraw()
	{
		System.out.println("whith sucess");
	}

	@Override
	public void deposit() {
		// TODO Auto-generated method stub
		System.out.println("depo sucess inrate is"+intrate);
	}

	@Override
	public void transfer() {
		// TODO Auto-generated method stub
		System.out.println("transfer sucess");
	}
	 public static void main(String[] args) {
		RBI r = new Sbi();
		r.deposit();
		r.withdraw();
		r.transfer();
	}

}
