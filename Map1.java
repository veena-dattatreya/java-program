package collec;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Map1 {

	public static void main(String[] args) {
	Map m=Map.of(1,"veena",3,"jeevan",2,"suresh",4,"vinay",5,"usha");
	
	HashMap h=new HashMap();
	h.putAll(m);
	System.out.println(h);
	
	LinkedHashMap lm=new LinkedHashMap();
	lm.putAll(m);
	System.out.println(lm);
	
	
    TreeMap<Object,Object>t=new TreeMap();
	t.putAll(m);
	System.out.println(t);
	System.out.println(t.entrySet());
	for(Map.Entry<Object,Object> e:t.entrySet())
	{
		System.out.println(e.getKey()+"   "+e.getValue());
	}
	
	

	}

}
