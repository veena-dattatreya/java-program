package bnumber_programs;

public class Palindrome {

	public static void main(String[] args) {
		/*int m=121,n=m;
		int rev=0;
		while(n>0)
		{
			int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		if(m==rev)
		{
			System.out.println(rev);
			System.out.println("number is palindrome");
		}
		else
		{
			System.out.println("not palindrome number");
		}*/
		int rev=0;
		for(int n=121;n>0;n=n/10)
		{
			int rem=n%10;
			rev=rev*10+rem;
		}
		System.out.println(rev);
	}

}
