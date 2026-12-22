package exception;
class PasswordException extends RuntimeException
{

}




class Device
{
	private String password;
	public String getPassword()
	{
		return password;
	}
	
	public void setPassword(String password)
	{
		if(password.length()>=8)
		{
			this.password=password;
		}
		else
		{
			throw new PasswordException();
		}
	}
}



public class Laptop {

	public static void main(String[] args) 
	{
		Device d=new Device();
		System.out.println(d.getPassword());
		d.setPassword("agsbhhggvff");
		d.setPassword("shsh");
		System.out.println(d.getPassword());
		
	}
}

