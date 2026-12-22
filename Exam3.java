package exception;

public class Exam3 {
	String s1;

	public static void main(String[] args) {
		
		String s=null;
		
		//String s="abcd";
		
		Exam3 e=new Exam3();
		System.out.println(e.s1);
		try 
		{
		System.out.println(s.length());
		
		}
		catch(NullPointerException i)
		{
			System.out.println("create an object");
		}
	}
	}