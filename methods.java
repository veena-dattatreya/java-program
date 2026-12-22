package basicjava;

public class methods {
	public static void test()
	{
		System.out.println("this is method");
	}
	public static void test1(int a)
	{
		System.out.println(a);
		
	}
	public void demo()
	{
		System.out.println("non static method");
	}
	public void demo1(String s)
	{
		System.out.println(s);
		
	}

	public static void main(String[] args) 
	{
     test();
     test1(4);
    
		methods m=new methods();
		m.demo();
		m.demo1("veena");
		
		
	}

}
