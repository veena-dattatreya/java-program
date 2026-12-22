package con_over;

public class Vehical {
	Vehical ()
	{
		System.out.println("vehical informaton");
		
	}
	Vehical (String type)
	
	{
		this();
		System.out.println("vehical type:"+type);
		
	}
	Vehical (String type,int number)
	{
		this(type);
		System.out.println("vehical number:"+number);
		
	}
	public static void main(String[] args) {
		new Vehical("car",3456);
		
		
	}

}
