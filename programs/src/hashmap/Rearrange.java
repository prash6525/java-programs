package hashmap;
import java.util.*;
import java.util.HashMap;
import java.util.Set;

public class Rearrange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String,Integer> hm=new HashMap<>();
		String[] arr= {"Hi","to","Hi","bye","to"};
		for(int i=0;i<arr.length;i++)
		{
			String val=arr[i];
			if(hm.containsKey(val))
			{
				int cur=hm.get(val);
				hm.put(val,cur+1);
			}
			else
			{
				hm.put(val, 1);
			}
		}
		for(String s:hm.keySet())
		{
			System.out.println(s);
		}

	}

}
