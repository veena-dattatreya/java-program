package collec;

import java.util.ArrayList;

public class List2 {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add(0, 5);
		al.add(1,4);
		al.add(2,5);
		al.add(3,8);
		System.out.println(al);
		al.add(1,6);
		System.out.println(al);
		
	}

}
