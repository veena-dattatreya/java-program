package basicprgm;

import java.util.Scanner;

public class pgm3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter grade");
		char gd=sc.next().charAt(0);
		if(gd=='A')
		{
			System.out.println("first class");
		}
		else if(gd=='B')
		{
			System.out.println("second class");
		}
		else if(gd=='C')
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}

}
