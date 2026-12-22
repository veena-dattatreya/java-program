package bnumber_programs;

public class Power {

	public static void main(String[] args) {
		int power=1;
		int base=2;
		int exp=3;//exponent
		for(int  i=1;i<=exp;i++)
		{
			power=power*base;
		}
		System.out.println("2 power of 3"+"->"+power);
	}

}
