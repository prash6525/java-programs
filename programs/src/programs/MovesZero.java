package programs;
import java.util.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MovesZero {

	public static void main(String[] args) {
	int nums[]= {4,5,1,4,1,3};
	int target=9;
	HashMap<Integer,Integer> map=new HashMap<>();
	for(int i=0;i<nums.length;i++)
	{
		if(map.containsKey(nums[i]))
		{
			map.put(nums[i],map.get(nums[i])+1);
		}
		else 
		{
			map.put(nums[i], 1);
		}
	}
	int max=0;
	for(Map.Entry<Integer,Integer> e:map.entrySet())
	{
		if(e.getValue()==1)
		{
			System.out.println(e.getKey()+" "+e.getValue());
			max=Math.max(max,e.getKey());
		
		}
	
	}
	System.out.println(max);
	
	}
}
