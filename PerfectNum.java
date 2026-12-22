package bnumber_programs;

public class PerfectNum {

	public static void main(String[] args) {
		int n=6;
		int sum=0;
		for(int i=1;i<n;i++)
		{
			int rem=n%i;
			if(rem==0)
			{
				sum=sum+i;
			}
		}
		if(sum==n)
		{
			System.out.println("perfectnumber");
		}
		else
		{
			System.out.println("not perfect number");
		}
	}

}
