package bnumber_programs;

public class FibinocciCheck {
	
	public static void main(String[] args) {
		int n1=0,n2=1;
		int m=13;
		
	
	System.out.print(n1+",");
	
	
	for(int i=1;i<=10;i++)
	{
	 int sum=n1+n2;
	n1=n2;
	n2=sum;
	System.out.print(sum+",");
    if(sum==m|| m==0)
	{
		System.out.println("it is a febinocci number");
	}
	
	}

}
}