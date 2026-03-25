package collectionpractise;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class Hashmap {

	public static void main(String[] args) {
		HashMap<Character,Integer> k=new HashMap<>();
		k.put('I', 1);
		k.put('V', 5);
		k.put('X', 10);
		k.put('L', 50);
		k.put('C', 100);
		k.put('D', 500);
		k.put('M', 1000);
		//REtrieval of keys from map
		
		Set<Character> keys=k.keySet();
		for(Character x:keys)
		{
			System.out.println(x);
		}
		
		//retrive values from map
		//Collection<String> values=k.values();
		//for(String value:values)
		{
//	System.out.println(value);
		}
		
		//for(Integer y:keys)
		//{
		//	System.out.println(y +  " "+k.get(y));
		//}
		Scanner sc=new Scanner(System.in);
		String a=sc.next();
		int result=0;
		System.out.println(a);
		for(int i=0;i<a.length();i++)
		{
			result+=k.get(a.charAt(i));
		}
		System.out.println(result);
		
		for(Map.Entry<Character, Integer> entery:k.entrySet())
		{
			System.out.println(entery.getKey()+" "+entery.getValue());
		}

	}

}


