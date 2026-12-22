package basicprgm;

public class Lastdigt {

	public static void main(String[] args) {
		int n=32946;
		int ld=n%10;//to extract last digit
		
		int rld=n/10;//to remove last digit
		
		System.out.println("lastdigt "+ld);
		System.out.println("qutiont "+rld);
	}

}
