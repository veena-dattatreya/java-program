package exception;
import java.io.*;
class QuantityException extends RuntimeException
{
	
}

class Pot {
	private int quantity;
	public int getQuantity()
	{
		return quantity;
	}
	public void setQuantity(int quantity)
	{
		if(quantity>=6)
		{
	    this.quantity=quantity;
		}
		else
		{
			//System.out.println("minimum quanity is 6");
			throw new QuantityException();
		}
	}}
	
	public class Pots{
	public static void main(String[] args) {
		Pot p=new Pot();
		System.out.println(p.getQuantity());
		p.setQuantity(4);
		System.out.println(p.getQuantity());
	}

}
