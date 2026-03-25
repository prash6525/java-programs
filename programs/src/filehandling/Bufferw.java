package filehandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.*;

public class Bufferw {

	public static void main(String[] args) throws Exception {
		FileWriter fw=new FileWriter("first.txt",true);
		BufferedWriter bw= new BufferedWriter(fw);
		//anonymous objects
		//BufferedWriter bw= new BufferedWriter(new FileWriter("first.txt",true));
		BufferedReader br=new BufferedReader(new FileReader("first.txt"));
		
		//bw.write("this is bufferd reader ");
		//bw.write("checking for adding new line\n java is hard in beginging");
		int x,count=0;
		while((x=br.read())!=-1)
		{
			System.out.print((char)x);
			count++;
		}
		System.out.println(count);
		br.close();

	}

}
