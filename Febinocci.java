package bnumber_programs;

public class Febinocci {

	public static void main(String[] args) {
		int n1=0,n2=1;
		
		System.out.println(n1);
		for(int i=1;i<=10;i++)
		{
		 int sum=n1+n2;
		n1=n2;
		n2=sum;
		System.out.println(sum);
		}
	}

}
