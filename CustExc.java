package basicjava;

public class CustExc {

	public static void main(String[] args) throws AgeException {
		CustomizeException e=new CustomizeException();
		System.out.println(e.getAge());
		e.setAge(6);
		System.out.println(e.getAge());

	}

}
