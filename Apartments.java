package constructor;

public class Apartments {
	int flat_num;
	String flat_name;
	int block_num;
	
	public Apartments(int num,String name,int block)
	{
		flat_num=num;
		flat_name=name;
		block_num=block;
	}
	
	public static void main(String[] args) {
		Apartments a1=new Apartments(4,"veena",1);
		System.out.println("flat no:"+a1.flat_num);
		System.out.println("flat name:"+a1.flat_name);
		System.out.println("flat block:"+a1.block_num);
		Apartments a2=new Apartments(5,"jeevan",2);
		System.out.println("flat no:"+a2.flat_num);
		System.out.println("flat name:"+a2.flat_name);
		System.out.println("flat block:"+a2.block_num);
	}

}
