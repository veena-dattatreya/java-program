package collec;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class List1 {

	public static void main(String[] args) {
		List list=List.of("veeena","jeevan",45);
		ArrayList al=new ArrayList();
		al.addAll(list);
		System.out.println(al);
		
		Vector v=new Vector();
		v.addAll(list);
		System.out.println(v);
		
		Stack s=new Stack();
		s.addAll(list);
		s.add(3,45);
		System.out.println(s);
		System.out.println(list);
		s.push("veena");
		System.out.println(s);
		
		
		
		

	}

}
