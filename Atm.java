package basicprgm;
import java.util.Scanner;

public class Atm {

	public static void main(String[] args) {
		int bal=0;
		      
		      while(true)
		      {
		     System.out.println("1.a/c details,2.deposit,3.withdraw,4.check balance");
		     System.out.println("-------------------");
		
				Scanner sc=new Scanner(System.in);
				System.out.println("enter choice");
				int choice=sc.nextInt();
				
				switch(choice)
				{
				case 1:
				{  System.out.println("a/c holder name-veena");
					System.out.println("a/c 5677888899");
					System.out.println("IFSC code-CAN1233");
				System.out.println("Canara bank");
				}
				break;
			
				case 2:
				{
					System.out.println("enter amount");
					int dep=sc.nextInt();
					bal=bal+dep;
					System.out.println(bal);
					
				}
				break;
				case 3:
				{
					System.out.println("enter amount");
					int wd_am=sc.nextInt();
					if(bal>wd_am)
					{
					bal=bal-wd_am;
					System.out.println(bal);
					}
					else
					{
						System.out.println("insufficient");
					}
				}
				break;
				case 4:
				{
					System.out.println("balance:"+bal);
					
				}
				break;
				case 5:
				{
					System.out.println("thank you,visit again");
					System.exit(0);
				}
				
				
				}
				
		     }
		     
		      
	}


	}


