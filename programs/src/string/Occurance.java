package string;

public class Occurance {

	public static void main(String[] args) {
		String  s="Hello world";
		int count=0;
		char a[]=s.toCharArray();
		for(int i=0;i<a.length;i++)
		{
			if(a[i]=='l')
				count++;
		}
		System.out.println(count);

	}

}
