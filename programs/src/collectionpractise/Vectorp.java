package collectionpractise;

import java.util.Vector;

public class Vectorp {

	public static void main(String[] args) {

		Vector v1=new Vector();
		v1.add("prashant");
		v1.add(0,"raj");
		v1.add("ram");
		Vector v2=new Vector();
		v2.add(0,"raj");
		v2.add("ram");
		v2.add("prashant");
		v1.addAll(v2);
		System.out.println(v1);
	}

}
