package string;

import java.util.Arrays;

public class Wordreverse {

	public static void main(String[] args) {
	 String s="java is easy";
     String []arr=s.split(" ");
     String []arr1=new String[arr.length];
     System.out.println(Arrays.toString(arr));
     int j=0;
     for(int i=arr.length-1;i>=0;i--)
     {
    	 arr1[j]=arr[i];
    	  j++;
     }
     System.out.println(Arrays.toString(arr1));
}
}