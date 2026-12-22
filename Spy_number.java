package bnumber_programs;

import java.util.Scanner;

public class Spy_number {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int n=sc.nextInt();
		int sum=0;
		int prod=1;
		while(n>0)	
		{
			int rem=n%10;
			
			sum=sum+rem;
			prod=rem*prod;
			n=n/10;
			}
			if(sum==prod)
			{
				System.out.println("spy number");
			}
			else
			{
				System.out.println("not spy number");
			}
		
			
		}
}

