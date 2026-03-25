package filehandling;
import java.io.*;

public class Rfile 
{

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		//File f=new File("first.txt"); 
		FileWriter fw=new FileWriter("first.txt",true);// appending -true
		fw.write("first file program");
		fw.write("no file created added to existing first .txt file");
		fw.close();
		System.out.println("new line written in file");
		

	}

}
