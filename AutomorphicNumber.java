package bnumber_programs;

public class AutomorphicNumber {

	public static void main(String[] args) {
		int n=6;//6,5,25
		int sq=n*n;
		while(n>0)
		{
			int rem1=n%10;
			int rem2=sq%10;

			if(rem1==rem2)
			{
				n=n/10;
				sq=sq/10;
				System.out.println(rem1+"="+rem2);


			}
			else
			{

				break;
			}
		}
		if(n==0)
		{
			System.out.println("Automorphic number");
		}
		else
		{
			System.out.println("not Automorphic number");
		}
	}

}
