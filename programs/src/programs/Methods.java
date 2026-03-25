package programs;

public class Methods {
//methods are block of to perform certain task
// every method should return back value
// Reusable and C it is called functions
	 static int add(int a,int b) {// formal parameters
		 int sum=0;
		 for(int i=a;i<=b;i++)
		 {
			 sum+=i;
			 
		 }
		return sum;
		
	}
	
	public static void main(String[] args) {
		
		//add(1,10);// actual parameters
		System.out.println(add(22,5));

	}

}
