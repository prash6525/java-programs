package string;

import java.util.Arrays;

public class Reverse {

	public static void main(String[] args) {
	String s="java is super";
	char a[]=s.toCharArray();
	int j=0;
	char v[]=new char[s.length()];
	for(int i=s.length()-1;i>=0;i--)
	{
		v[j]=a[i];
		j++;
	}
System.out.println(Arrays.toString(v));
for(int i=0;i<v.length;i++)
{
	System.out.print(v[i]);
}
	}

}
