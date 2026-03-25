package collections;

import java.util.Arrays;

public class Majorityele {

	public static void main(String[] args) {
		int arr[]= {3,2,3};
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length-i-1;j++)
			{
				if(arr[j]>arr[j+1])
				{
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=arr[j];
				}
			}
			
		}
		int maj=arr[arr.length/2];
		System.out.println(Arrays.toString(arr));
		System.out.println(maj);
	
		return maj;

	}

}
