package multithreading;

public class Runnabledemo implements Runnable {

	
	public void run()
	{ for(int i=0;i<10;i++)
		System.out.println("run method");
	}
	
	public void run2()
	{
		for(int i=0;i<5;i++)
			System.out.println("method 2 ");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Runnable r1 =new Runnabledemo();
         Runnable r2 =new Runnabledemo();
         
         Thread t1=new Thread(r1);
         Thread t2=new Thread(r2);
         t1.start();
         t2.start();
         
	}

}
