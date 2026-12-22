package bnumber_programs;

public class SumOfFactorialsOfEachDigits {

	public static void main(String[] args) {
		int n=123;
		int fact=1;
		int sum=0;
		while(n>0)
		{
		int digit=n%10;
		n=n/10;
		for(int i=1;i<=digit;i++)
		{
			fact=fact*i;
		}
		System.out.println(digit+"->"+fact);
		sum=sum+fact;
		fact=1;
		
		}
		System.out.println("sum of factorials-"+sum);
	}

}
