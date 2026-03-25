package collections;
import java.util.*;

public class Mapd {

	public static void main(String[] args) {
		Map<Integer,String> m=new HashMap();
		m.put(123,"prashanth ");
		m.put(456,"rahul");
		m.put(789,"rohith");
		m.put(147,"mahesh");
		m.put(123,"prashanth ");
		System.out.println(m);
		
		Collection c=m.keySet();// gets all keys of values
		System.out.println(c);
		Collection c1=m.values();//gets all values of keys
		System.out.println(c1);
		
		
		Set s= m.entrySet();
		Iterator itr=s.iterator();
		while(itr.hasNext())
		{
			Map.Entry m1=(Map.Entry) itr.next();
			System.out.println(m1.getKey()+ " "+m1.getValue());
		}

	}

}
