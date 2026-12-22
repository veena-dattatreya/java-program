package basicjava;

import java.util.Scanner;

public class ConditionalStatement {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your marks");
		int marks=sc.nextInt();
		
		if(marks<=100 && marks>85)
		{
			System.out.println("distinction");
		}
		else if(marks>70 && marks<85)
		{
			System.out.println("First calss");
		}
		else if(marks>50 && marks<70)
		{
			System.out.println("Second class");
	}
	else if(marks>35 && marks<50)
	{
	System.out.println("Avg");	
	}
	else
	{
		System.out.println("pass");
	}
}
}