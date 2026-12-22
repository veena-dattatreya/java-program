package bnumber_programs;

public class ExtractAllDigits {

	public static void main(String[] args) {
		int n=3489;
		while(n>0)
		{
		int rem=n%10;
		System.out.println("rem  " +rem);
		n=n/10;
		}
		
	}

}
