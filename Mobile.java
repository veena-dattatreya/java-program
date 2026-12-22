package exception;

class evice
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
		
		throw new StringIndexOutOfBoundsException();
				
			}
		}
	}



	public class Mobile {

		public static void main(String[] args) 
		{
			evice d=new evice();
			System.out.println(d.getPassword());
			d.setPassword("agsbhhggvff");
			
			System.out.println(d.getPassword());
			d.setPassword("shsh");
			
		}
	}
