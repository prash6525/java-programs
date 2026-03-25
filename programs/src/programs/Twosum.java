package programs;

import java.util.ArrayList;

public class Twosum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {7,1,5,3,6,4};
		ArrayList<Integer> l=new ArrayList<>();
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=0)
			{
				l.add(arr[i]);
			}
		}
		for(int x:l)
		{
			System.out.println(x);
		}
		while(l.size()<arr.length)
		{
			l.add(0);
		}
		System.out.println(l);
		
	}

}
