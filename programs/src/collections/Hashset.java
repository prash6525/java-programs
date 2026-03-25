package collections;

import java.util.*;

public class Hashset {

	public static void main(String[] args) {
		
		Set s=new LinkedHashSet();
		s.add(123);
		s.add("ABC");
		s.add(8.9);
		s.add("Hyderabad");
		
		Iterator itr=s.iterator();
		while(itr.hasNext())
		 System.out.println(itr.next());
		

	}

}
