package abstract_class;
abstract class Grandp
{
	public void data()
	{
		System.out.print("data of grandparent");
	
	}
	
}

public class Parent extends Grandp {
 
	public static void main(String[] args) {
		Parent p=new Parent();
		p.data();
	

}
}