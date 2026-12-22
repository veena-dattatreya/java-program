package constructor;

public class demo {
	public demo()
	{
		System.out.println("constructor is exected");
	}

	public static void main(String[] args) {
		System.out.println("starts");
		new demo();
		System.out.println("ends");
		}

}
