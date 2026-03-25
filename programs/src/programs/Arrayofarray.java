 package programs;
 import java.util.*;

public class Arrayofarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[][] arr; //declaration
		int[][] x= {{1,2,3},{3,4,5},{4,5,6}}; //Initialization
		System.out.println(x.length);
		int[][] arr1=new int[3][4];
		System.out.println("pls enter data items for 3*4 array");
		 for(int i=0;i<3;i++)
		 {
			 for(int j=0;j<4;j++) 
			 {
				 arr1[i][j]=sc.nextInt();
			 }
		 }
		 for(int i=0;i<3;i++)
		 {
			 for(int j=0;j<4;j++) 
			 {
				 System.out.print(arr1[i][j]);
			 }
			 System.out.println();//new line after every row
		 }
		 //Arrays of Arrays of vARYING Length
		 // 1 1
		 // 1 2 3 4
		 // 5 5 5
        sc.close();
	}

}
