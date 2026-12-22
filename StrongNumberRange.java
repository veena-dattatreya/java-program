package bnumber_programs;

public class StrongNumberRange {

	public static void main(String[] args) {
	for (int m=1;m<=500;m++)
	{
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
				
				   
						}
				sum=sum+fact;
			}
				
		if(sum==m)
			{
				System.out.println(m);
			}
		

	}

}
}