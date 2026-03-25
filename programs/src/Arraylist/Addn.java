package Arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Addn {
	int n ,b;
	ArrayList<Integer> arr=new ArrayList<>();
	public void add(int n,Scanner sc)
	{
		
		for(int i=0;i<n;i++)
		{
			int b=sc.nextInt();
			arr.add(b);
		}
		for(int i:arr)
		{
			System.out.println(i);
		}
		System.out.println("size of arraylist is"+arr.size());
		System.out.println("is empty"+arr.isEmpty());
	}
	public void sum()
	{
		int sum=0;
		for(int x:arr)
		{
			sum=sum+x;
		}
		System.out.println("sum of all elementsis" +sum);
	}
	public void max()
	{
		
		Integer arr1[]=arr.toArray(new Integer[0]);
		int max=arr1[0];
		for(int x:arr1)
		{
			if(x>max)
			{
				max=x;
				
			}
		}
		System.out.println("max element in a array"+max);
	}
	public void min()
     {
		
		Integer arr1[]=arr.toArray(new Integer[0]);
		int min=arr1[0];
		for(int x:arr1)
		{
			if(x<min)
			{
				min=x;
				
			}
		}
		System.out.println("min element in a array"+min);
	  }
	public void search(Scanner sc)
	{
		System.out.println("enter elemet to find");
		int f=sc.nextInt();
		System.out.println(arr.contains(f)+"At index"+arr.indexOf(f));
		
	}
	public void evenodd()
	{ 
		int even=0;
		int odd=0;
		for(int x:arr)
		{
			if(x%2==0) {
				even++;
			}
			else
			{
				odd++;
			}
		}
		System.out.println("total even numbers" + even+ "total odd numbers"+ odd);
	}
	public void remove(Scanner sc)
	{
		System.out.println("enter element to remove ");
		int r=sc.nextInt();
		for(int x:arr)
		{
			if(x==r)
			{
				arr.remove(Integer.valueOf(r));
			}
		}
		System.out.println("elemet after removing"+arr);
		
		
	}

	public static void main(String[] args) 
	{
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		Addn a=new Addn();
		a.add(n,sc);
		a.sum();
		a.max();
		a.min();
		a.search(sc);
		a.evenodd();
		a.remove(sc);
	}

}
