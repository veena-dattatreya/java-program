package encapsulation;
class Employee{

private long salary=2000000;
private String name="veena";
public long getSalary()
{
	return salary;
	}
public void setSalary(long salary)
{
	this.salary=salary;
			
}
public String getName()
{
	return name;}



public void setName(String name)
{
	this.name=name;
			}
}
public class Person {

	public static void main(String[] args) {
	Employee e=new Employee();
	long salary=e.getSalary();
	System.out.println(salary);
	e.setSalary(25000000);
	System.out.println(e.getSalary());
	e.setName("suresh");
	System.out.println(e.getName());

	}

}
