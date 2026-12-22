package access_modifier_new;
import access_modifier.Bank; 
public class Bank1 extends Bank {

	public static void main(String[] args) {
		Bank1 b1=new Bank1();//obj for child inherited
		System.out.println(b1.acc_no);
		b1.details();
		

	}

}
