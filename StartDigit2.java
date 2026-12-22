package bnumber_programs;

public class StartDigit2 {

	public static void main(String[] args) {
		int n=637338;
		while(n>=10)
		{
			n=n/10;
		}
		if(n%2==0)
		{
			System.out.println("started with even digit");
		}
		else
		{
			System.out.println("start with odd digit");
		}
	}

}
