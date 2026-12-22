package bnumber_programs;

public class Prime_num {

	public static void main(String[] args) {
		int n=33;
		int count=0;
		for(int i=1;i<=n;i++)
		{
			int rem=n%i;
			if(rem==0)
			{
				count++;
			
			}
		}
		if(count==2)
		{
			System.out.println("prime number");
		}
		else
		{
			System.out.println("not prime number");
		}
	}

}
