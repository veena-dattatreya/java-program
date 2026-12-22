package basicjava;
class AgeException extends Exception
{
	
}

public class CustomizeException {
	private int age=20;
	
	public int getAge()
	{
		return age;
	}
	public void setAge(int age) throws AgeException
	{if(age>=18)
	{
		this.age=age;
	}
	else
	{
		throw new AgeException();
	}
	}

	public static void main(String[] args) 
	{
		
		
	}

}
