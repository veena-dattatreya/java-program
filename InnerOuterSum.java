package bnumber_programs;

public class InnerOuterSum {

	public static void main(String[] args) {
		int n=3489;
		
	     
	     int inner_sum=0;
		int last_digit=n%10;
		n=n/10;
		while(n>9)
		{
			int rem=n%10;
			
			inner_sum=inner_sum+rem;
			n=n/10;
			
			
		}
		int outer_sum=n+last_digit;
		System.out.println("outer sum  "+outer_sum);
		System.out.println("inner sum   "+inner_sum);
		
		

	}

}
