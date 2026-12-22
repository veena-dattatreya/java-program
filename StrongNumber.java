package bnumber_programs;

public class StrongNumber {

	public static void main(String[] args) {
	

		int m=145;
	      int n=m;
			int sum=0;

			while(n>0)
			{
				int fact=1;
			  int digit=n%10;
				n=n/10;
				for(int i=1;i<=digit;i++)
				{
					fact=fact*i;
					System.out.println(fact);
				
				}
				System.out.println("---------");
				sum=sum+fact;
				System.out.println(sum);
				System.out.println("--------");

			}
		if(sum==m)
			{
				System.out.println("strong number");
			}
		else
		{
			System.out.println("not strong number");
		}
			



	}
}
