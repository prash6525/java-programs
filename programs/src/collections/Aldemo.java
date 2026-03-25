package collections;
import java.io.*;
import java.util.*;

public class Aldemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList a=new ArrayList();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.add(50);
		System.out.println(a);
		
		List<Integer> a1=new ArrayList();//generics
		a1.add(100);
		a1.add(200);
		a1.add(300);
		
		System.out.println(a1);
		System.out.println(a.size());
		a.addAll(a1);
		System.out.println(a);
		System.out.println(a.size());
		
		Iterator itr=a1.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		

	}

}
