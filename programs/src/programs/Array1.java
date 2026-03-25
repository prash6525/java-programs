package programs;
import java.util.*;

public class Array1 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int[] arr= new int[10];
		int sum=0;
	
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=1+(int) (Math.random()*100);
			sum+=arr[i];
		}
		for(int c:arr)
			System.out.println(c);
		System.out.println(sum);
		int min=arr[0];
		int max=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<min)//min ele in arr
				min=arr[i];
		}
		System.out.println(min+"is min element");
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)//max ele in arr
				max=arr[i];
		}
		System.out.println(max+"is max element");
		
		int[] arr1= {1,2,5,8,10,3,4};
		System.out.println("enter search element");
		int s=sc.nextInt();
		for(int i=0;i<arr1.length;i++)
		{
			if(arr1[i]==s)
			{
				System.out.println("element fount at :  " +i);
			}
			
		}
     sc.close();
	}
	

}
