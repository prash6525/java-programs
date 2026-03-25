package collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Hmap1 {

	public static void main(String[] args) 
	{
		int arr[]= {1,3,4,2,2};
		HashMap<Integer,Integer> map=new HashMap<>();
		for(int i=0; i<arr.length;i++)
		{
			int n=arr[i];
			if(map.containsKey(n))
			{
				int pre=map.get(n);
				map.put(n, pre+1);
			}
			else {
				map.put(n, 1);
			}
		}
		 Collection<Integer> Value=map.values();
	        {
	            for(Integer s:Value)
	            {
	                if(s > 1)
	                {
	                    return s;
	                }
	            }
	        }
	        
		
		
		Set<Integer> key=map.keySet();
				for(Integer s:key)
				{
					System.out.println(s);
				}
		for(Map.Entry<Integer, Integer> entery:map.entrySet())
		{
			System.out.println(entery.getKey()+" "+entery.getValue());
		}

	}

}
