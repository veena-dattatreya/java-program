package basicprgm;

public class Factors 
{

	public static void main(String[] args) 
	{
		int n=52;
		int count=0;
		for(int i=1;i<=n;i++)
		{
			int rem=n%i;
			if(rem==0)
			{
				System.out.println(i);//factors
				count++;

			}
		}
		System.out.println("no of factors  " +count);
	}

}
