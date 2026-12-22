package basicjava;

public class Program {

	public static void main(String[] args) {
		int a=3455;
		int sum=0;
		int count=0;
		while(a>0)
		 {    int b=a%10;
			 a=a/10;
			 
			 sum=sum+b;
			 count++;
			 
		 }
		System.out.println(sum);
			 

	}

}
