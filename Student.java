package constructor;

public class Student {
	
	public Student(int id)
	{
		System.out.println("student id:"+id);
	}

	public static void main(String[] args) 
	{
		new Student(3);
		new Student(4);

	}

}
