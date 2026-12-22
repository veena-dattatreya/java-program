package bnumber_programs;

public class SumOfDigits {

	public static void main(String[] args) {
		int n=3489;
		int sum=0;
		while(n>0)
		{
		int rem=n%10;
		System.out.println("rem  " +rem);
		n=n/10;
		sum=sum+rem;
		
		}
		System.out.println(sum);
		
	}

}
