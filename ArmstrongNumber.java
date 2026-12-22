package bnumber_programs;

public class ArmstrongNumber 
{

	public static void main(String[] args)
	{
		int n=153,n1=n,temp=n;
		int count=0;
		int sum=0;
		//counting digits
		while(n1>0)
		{
			int rem=n%10;
			n1=n1/10;
			count++;	
		}
		//power of each digits
		while(n>0)
		{  
			int power=1;
			int digit=n%10;
			n=n/10;
			for(int i=1;i<=count;i++)
			{
				power=power*digit;
			}
			sum=sum+power;
			System.out.println(sum);
		}

		System.out.println(sum);
		if(sum==temp)
		{
			System.out.println("Armstrong number");
		}
	}
}