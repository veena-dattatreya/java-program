package collec;

import java.util.*;

public class Col {
	

	public static void main(String[] args) {
		Set set=Set.of('j',45,"veena",567,67.8);
		
		HashSet h=new HashSet();
		h.addAll(set);
		System.out.println(h);	//random way
		Set<Integer> set1=Set.of(4,6,7,5);
		
		
		TreeSet t=new TreeSet();
		t.addAll(set1);
		System.out.println(t);//incremental way

	}

}
