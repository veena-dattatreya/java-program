package collec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Vector;
import java.util.Set;
import java.util.*;

public class Collection {
	

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		
		ArrayList c=new ArrayList();
		System.out.println(a.add(35));
		a.add(35);
		a.add(null);
		a.add(35.45);
		a.add("veena");
		a.add("jeevan");
		a.add('A');
		a.add('c');
		a.add(678f);
		System.out.println(a);
		System.out.println(a.remove(5));
		System.out.println(a.get(3));
		System.out.println(a.contains(null));
		//a.clear();
		System.out.println(a);
		System.out.println(a.remove((Object)35));
		System.out.println(a);
		 List list = List.of("Apple", "Banana", "Cherry",34,56,78);
		// System.out.println(list);
		 System.out.println(a.addAll(list));
		 System.out.println(a);
		 System.out.println(a.getClass());
		 System.out.println("**************");
		 
		 Vector v=new Vector();
		 v.addAll(list);
		 System.out.println(v);
		 Set s=Set.of(23,45,56,78,88,67);
		 System.out.println("********");
		  HashSet h= new HashSet();
		  h.addAll(s);
		  System.out.println(h);
		  

		
		
		
	}

}
