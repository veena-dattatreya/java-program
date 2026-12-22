package bnumber_programs;

public class factorial {

	public static void main(String[] args) {
		int n=253;

		while(n>0){
		int rem=n%10;
		n=n/10;

		int fact=1;
		for(int i=1;i<=rem;i++)
		{
		fact=fact*i;
		}
		System.out.println(rem+"->"+fact);
		
	

		}

		/*find factorial of  prime digit
		int n=43625;

		o/p:- factorial of prime digit
		5->120
		2->2
		3->6 */

	}

}
