package constructor;

public class Employee {
	public Employee(int id,long ph_no, int salary)
	{
		System.out.println("id:"+id);
		System.out.println("ph_no:"+ph_no);
		System.out.println("salary"+salary);
	
	}

	public static void main(String[] args) {
		new Employee(5,2345678923l,45000);
		System.out.println("------------------");
		new Employee(6,7564783920l,550000);
		System.out.println("------------------");
		new Employee(7,8564783920l,100000);
		

	}

}
