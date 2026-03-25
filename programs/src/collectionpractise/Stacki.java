package collectionpractise;

import java.util.Stack;

public class Stacki {

	public static void main(String[] args) {
		Stack<String> book=new Stack<>();
		book.add("red");
		book.add("blue");
		book.add("black");
		System.out.println(book.peek());
		System.out.println(book.search("blue"));System.out.println(book.indexOf("blue "));

	}

}
