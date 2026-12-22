package collec;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Sets1 {

	public static void main(String[] args) 
	{  
       Set set=Set.of(2,3,4,5,6,'e');
       
       HashSet h=new HashSet();
         h.addAll(set);
         System.out.println(set);
         
         
       LinkedHashSet lh=new LinkedHashSet();
       lh.addAll(set);
       System.out.println(lh);
       
       TreeSet t=new TreeSet();
       t.addAll(set);
       System.out.println(t);
		
	}

}
