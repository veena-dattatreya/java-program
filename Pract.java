package interface_1;
import java.util.Scanner;

public class Pract {
	

	public static void main(String[] args) {
		int i[]=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("please enter values");
		for(int a=0;a<i.length;a++)
		{
			i[a]=sc.nextInt();
			
			
		}
		for(int j=0;j<i.length;j++)
		{
		System.out.println(i[j]);
		}
		
		
		
	}

}
