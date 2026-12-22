package encapsulation;

public class Student {
	private static float marks =34.5f;

	public static void main(String[] args) {
		System.out.println("marks:"+marks);
	}

}
/*just to show the privecy of the one class get error if we called in the other class bcz its private var
 * package encapsulation;

public class Student1 {

	public static void main(String[] args) {
		System.out.println(Student.marks);

	}

}*/
