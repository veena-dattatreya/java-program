package Pattern;

public class UpperMirrorTRiangle {

	public static void main(String[] args) {
		int n=4;
		System.out.println("UpperTrangle mirror pattren");
		System.out.println("------------");
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=(n*2-1);j++)
			{
				if((i>=j )||(i+j>=n*2))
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


