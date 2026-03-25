package programs;

public class Outer {
	private int data=100;
	class Inner{
		void msg() {
			System.out.println(data);
		}
		
	}
	
	public static void main(String[] args) {
		Outer out=new Outer();
		Outer.Inner in=out. new Inner();
		in.msg();
	}
	

}
