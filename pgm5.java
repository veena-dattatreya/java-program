package basicprgm;

import java.util.Scanner;

public class pgm5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter month number 1 to 12");
		int a=sc.nextInt();
		if(a==1)
		{
			System.out.println("jan");
		}
		if(a==2)
		{
			System.out.println("feb");
		}
		else if(a==3)
		{
			System.out.println("mar");
		}
		else if(a==4)
		{
			System.out.println("apr");
		}
		else if(a==5)
		{
			System.out.println("may");
		}
		else if(a==6)
		{
			System.out.println("jun");
		}
		else if(a==7)
		{
			System.out.println("jul");
		}
		else if(a==8)
		{
			System.out.println("aug");
		}
		else if(a==9)
		{
			System.out.println("sep");
		}
		else if(a==10)
		{
			System.out.println("oct");
		}
		else if(a==11)
		{
			System.out.println("nov");
		}
		else 
		{
			System.out.println("dec");
		}
		
	}

}
