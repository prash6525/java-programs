package filehandling;
import java.io.*;

public class Rwfile  {

	public static void main(String[] args) throws IOException {
		
		FileReader fr=new FileReader("Rwfile.java");
		FileWriter fw=new FileWriter("abc.txt");
		
		int x;
		while((x=fr.read())!=-1)
		{
			fw.write(x);
			System.out.println((char)x);
			
		}
	System.out.println("file read and written to abc .txtx");
            
		
		fr.close();
		fw.close();
	}

}
