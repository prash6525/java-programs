package string;

import java.util.Arrays;

public class Upperreverseodd {

	public static void main(String[] args) {
		String input="This is a test String!!";
		String[] c=input.split(" ");
		for(int i=0;i<c.length;i++)
		{	
		  if(i%2!=0)
		  {
			  c[i]=c[i].toUpperCase();
		  }
		  
		}
		System.out.println(Arrays.toString(c));
		
	}

}
