package basicprgm;

import java.util.Scanner;

public class pgm4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter character");
		 char ch=sc.next().charAt(0);
		for (ch='a';ch>='z';ch++)
		{
			System.out.println("Uppercase");
		}
		//else if(ch=='a')
		{
			System.out.println("lowercase");
		}
		//else if(ch=='$')
		{
			System.out.println("special character");
		}
		//else
		{
			System.out.println("number");
		}
	}

}
