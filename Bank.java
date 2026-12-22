package encapsulation;

import java.util.Scanner;

class Account{
	private String user_name="veena";
	private int pin=3456;
	
	public int getPin()
	{
		return pin;
	}
	
	public void setPin(int pin)
	{
		if(pin==3456)
			{
			this.pin=pin;
			}
		else
		{
			System.out.println("please enter correct pin");
			}
		}


	
    
	public String getUser_name()
	{
		return user_name;
	}
	
	public void setUser_name(String user_name)
	{
		if(user_name=="veena")
		{
			this.user_name=user_name;
		}
		else
		{
			System.out.println("please enter valid user name");
		}
    }
	
	}

public class Bank {
	

	public static void main(String[] args)
	{
	Scanner sc=new Scanner(System.in);
		
		Account a= new Account();
        System.out.println("username:"+a.getUser_name());
		System.out.println("pin:"+a.getPin());
		System.out.print("enter yur pin");
		int pin=sc.nextInt();
		a.setPin(pin);
		System.out.print("enter user name");
	
		String user_name=sc.next();
		a.setUser_name(user_name);

			}
}