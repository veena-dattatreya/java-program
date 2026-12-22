package exception;

public class Exam4 {

	public static void main(String[] args) {
		String s="See You";
		try {
		for(int i=0;i<=s.length();i++)
		{
			System.out.println(s.charAt(i));
		}
		}
		
	catch(StringIndexOutOfBoundsException e)
		{
		System.out.println("please dont exceed the range");
		}
		
	
	
	}

}
