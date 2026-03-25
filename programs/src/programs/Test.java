package programs;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr;//array deceleration
		arr=new int[10];//array definition / space allocated
		
		int[] marks=new int[6];//array definition /creation
		
		int[] mark={6,7,8,9,10};// array initialization(at the time declaration providing data to array)
		System.out.println(mark.length);
        for(int i=0;i<mark.length;i++)
        {
        	System.out.println(mark[i]);
        }
        
        for(int c:mark)
        	System.out.println(c);
		String[] cities={"hyd","ban","che","luc"};
		for(String m:cities)
			System.out.println(m);

	}

}
