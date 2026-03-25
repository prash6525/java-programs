package anonymousclass;

public abstract class Person {
	abstract void eat();
	
	void speak() { 
		System.out.println("english");
	}
	public static void main(String[] args) {
		Person p=new Person() {
			void eat()
			{
				System.out.println("fruit");
			}
			
			void speak() {
				System.out.println("telugu");
			}
		};
		p.eat();
		p.speak();
	}
	

}
