package exception;

import java.util.Scanner;

public class Exam1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("welcome");
		System.out.println("enter 1st number");
		int a=sc.nextInt();
		System.out.println("enter 2nd number");
		int b=sc.nextInt();
		
		try
		{
		System.out.println("res:"+a/b);
		}
		
		
		/*catch(ArithmeticException i)
		{
			System.out.println("please enter valid  input");
	   }
*/
		
		
		finally
		{
			System.out.println("please visit again");
		}
		
		System.out.println("Thank you for visiting");//not execute after finally block
		}
		
	}


