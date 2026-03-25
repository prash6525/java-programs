package string;

import java.util.ArrayList;

public class Space {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="java is super";
	  char[] b=s.toCharArray();
	  int count=1;
	  for(int i=0;i<b.length;i++)
	  {
		  if(b[i]==' ')
			   count++;
	  }
	  System.out.println(count);

	}

}
