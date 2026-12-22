package interface_1;
interface Parent
{
	void data();
}

class Son implements Parent {
	public void data()
	{
		System.out.println("data of parent");
	}
}
public class Child{
	public static void main(String[] args) {
		Son c=new Son();
		c.data();
		
	}
}

