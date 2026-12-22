package interface_1;

import abstract_class.override;

public class Exam2 implements Exam1{
	@override 
	 public int add(int a,int b)
	{
		return (a+b);
	}

	public static void main(String[] args) {
		 Exam2 e=new Exam2();
		int res= e.add(20,30);
System.out.println(res);
	}

}
