package Arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Addele {

	public static void main(String[] args) {
		ArrayList<Integer> arr=new ArrayList<>();
		Scanner sc =new Scanner(System.in);
		int a=sc.nextInt();
		
		for(int i=0;i<a;i++)
		{
			int s=sc.nextInt();
			arr.add(s);
		}
		for(int i=0;i<arr.size();i++)
		{
			System.out.println(arr.get(i));
		}
		
	}

}
