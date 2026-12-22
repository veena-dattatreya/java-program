package basicjava;

import java.util.TreeMap;
import java.util.TreeSet;

import java_tek.Tree_Map;

public class Exception1 {

	public static void main(String[] args) {
		String s="veena";
		System.out.println(s);
	    String s1=null;
		System.out.println(s1.length()); //NullPointerException
		
		TreeMap <Integer,Object>t=new TreeMap<Integer,Object>();
		t.put(3, 3);
		t.put(4,4);
		t.put(9, 't');                  //ClassCastException
		System.out.println(t);
		
		
		String s2="priyanka";
		for(int i=0;i<=s2.length();i++)
		{
			System.out.println(s2.charAt(i));//java.lang.StringIndexOutOfBoundsException
		}
		
		
		int x[]= {3,3,4,5,5};
		for(int j=0;j<=x.length;j++)     //java.lang.ArrayIndexOutOfBoundsException
		{
			System.out.println(x[j]);
		}

	}

}
