package bnumber_programs;

public class FactorialDigit {

	public static void main(String[] args) {
		int n=123;
		int fact=1;
		while(n>0)
		{
		int digit=n%10;
		n=n/10;
		for(int i=1;i<=digit;i++)
		{
			fact=fact*i;
		}
		System.out.println(digit+"->"+fact);
		fact=1;
		}
	}

}
