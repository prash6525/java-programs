package excption.handling;
import java.util.*;
public class Votingapp {
 static void validate(int age) throws Invalidage 
 {
	 if(age <18)
		 throw new Invalidage("underage");//throw -explicitly
	 else
		 System.out.println("pls vote");
 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
     try {
		validate(23);
	 } catch (Invalidage e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	 }
     try {
		validate(16);
	} catch (Invalidage e) {
		System.out.println("check ur age");
		e.printStackTrace();
	}
     finally {
    	 System.out.println("thank u for comibg to vote");
     }
	}
	

}
