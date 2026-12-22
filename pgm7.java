package basicprgm;

import java.util.Scanner;

public class pgm7 {

	public static void main(String[] args) {
		System.out.println("1.addtion,2.subtraction,2.multiplication,4.division");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter choice");
		int choice=sc.nextInt();
		switch(choice)
		{
		case 1:
		{
			System.out.println("enter a");
			int a=sc.nextInt();
			System.out.println("enter b");
			int b=sc.nextInt();
			System.out.println("addition:"+(a+b));
		}
		break;
	
		case 2:
		{
			System.out.println("enter a");
			int a=sc.nextInt();
			System.out.println("enter b");
			int b=sc.nextInt();
			System.out.println("sub:"+(a-b));
		}
		break;
		case 3:
		{
			System.out.println("enter a");
			int a=sc.nextInt();
			System.out.println("enter b");
			int b=sc.nextInt();
			System.out.println("mul:"+(a*b));
		}
		break;
		case 4:
		{
			System.out.println("enter a");
			int a=sc.nextInt();
			System.out.println("enter b");
			int b=sc.nextInt();
			System.out.println("div:"+(a/b));
		}
		break;
		default:
		{
			System.out.println("please enter correct choice,thanks");
		}
		}

	}

}
