package multithreading;
import java.util.*; 

public class Multi extends Thread {
	
	public void run()
	{ for(int i=0;i<10;i++)
		
        try {
        	System.out.println(i);
			Thread.sleep(1000,0);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        System.out.println("thread slept");
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          Multi m= new Multi();
    
          
          m.start();
       
       
  
	}

}
