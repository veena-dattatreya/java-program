package basicprgm;

import java.util.Scanner;

public class tables {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter choice 1 to 20");
		int i=sc.nextInt();
		for(int j=1;j<=10;j++)
		{
			System.out.println(i+"*"+j+"="+i*j);
		}
	}

}
