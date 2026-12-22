package array;

public class ex2 {

	public static void main(String[] args) {
		char grade[]=new char[5];
		grade[0]='A';
		grade[1]='C';
		grade[2]='A';
		grade[3]='B';
		grade[4]='C';
		for(int i=grade.length-1;i>=0;i--)
		{
			System.out.println(grade[i]);
		}	
		for(int i=0;i<grade.length;i++)
		{
			System.out.println(grade[i]);
		}	
		}
		

	}


