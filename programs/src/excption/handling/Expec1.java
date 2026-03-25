package excption.handling;
import java.util.*;

public class Expec1 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter first num");
	int a =sc.nextInt();
	System.out.println("enter second num");
	int b=sc.nextInt();
	try
	{
		int c =a/b;
		System.out.println(c);
	}
	catch(Exception e)
	{
		System.out.println(e);
		e.printStackTrace();
	}
	}

}
