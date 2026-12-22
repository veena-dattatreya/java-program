package con_over;

public class Form {
	Form (String name,long ph_no,String gmail,String DOB)
	{
		System.out.println("name:"+name);
		System.out.println("ph_no:"+ph_no);
		System.out.println("gmail:"+gmail);
		System.out.println("DOB:"+DOB);
		
	}
	
	Form(String name,long ph_no)
	{
		System.out.println("name:"+name);
		System.out.println("ph_no:"+ph_no);
	}
	Form (String name,String DOB)
	{
		System.out.println("name:"+name);
		System.out.println("DOB:"+DOB);
		
	}

	public static void main(String[] args) {
		
		new Form("veena",56784935467l,"veena.s@gamil", "4 sep");
		System.out.println("--------------");
		new Form("jeevan","10 may");
		System.out.println("--------------");
		new Form("suresh",3647589398l);
		

	}

}
