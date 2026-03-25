package collections;
import java.util.*;
public class Ll {

	public static void main(String[] args) {
		List<String> l =new LinkedList();
		l.add("hyd");
		l.add("chennai");
		l.add("delhi");
		l.add("banglore");
		l.add("mumbai");
		System.out.println(l);
		
		ListIterator<String> ltr=l.listIterator();
				while(ltr.hasNext())
				{
					String str =ltr.next();
					if(str.equals("delhi"))
					   ltr.remove();
					if(str.equalsIgnoreCase("mumbai"))
					  ltr.set("pune");
				}
				System.out.println(l);

	}

}
