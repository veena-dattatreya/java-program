package Pattern;

public class Z_pattren {
 
	
	//c pattren
	public static void main(String[] args) {
		int n=4;
		System.out.println("c pattren");
		System.out.println("------------");
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				
				if(j==1||i==1||i==n)
				{
			System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
				
				
			}
			System.out.println();
		}
		
		//primary diognal
		
		System.out.println("primary diognal");
		System.out.println("------------");
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				
				if(i==j)
				{
			System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
				
				
			}
			System.out.println();
		}
		
		//secondary diognal
		System.out.println("secondary diognal");
		System.out.println("------------");
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				
				if(i+j==n+1)
				{
			System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
				
				
			}
			System.out.println();
		}
		//box pattren
		
		System.out.println("box pattren");
		System.out.println("------------");
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				
				if(j==1||i==1||i==n||j==n)
				{
			System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
				
				
			}
			System.out.println();
	}
		




// z pattren
System.out.println("Z pattren");
System.out.println("------------");
for(int i=1;i<=n;i++)
{
	for(int j=1;j<=n;j++)
	{
		
		if(i==1|i==n ||j+i==n+1)
		{		
			System.out.print("* ");
		}
		else
		{
			System.out.print("  ");
		}
	}
		
	System.out.println();
	}


}
}