package bnumber_programs;

public class AutomorphicRange {

	public static void main(String[] args) {
		for(int m=1;m<=25;m++)
		{
			int n=m;
			int sq=n*n;
			while(n>0)
			{
				int rem1=n%10;
				int rem2=sq%10;
              System.out.print(n +" ");
				if(rem1==rem2)
				{
					n=n/10;
					sq=sq/10;
				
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
}