package collection;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class HashMapConceptByNavin {

	public static void main(String[] args) {
		
		HashMap<String,Integer> map = new HashMap<String,Integer>();
		//LinkedHashMap<String,Integer> map = new LinkedHashMap<String,Integer>();
		
		map.put("Shubham", 29);
		map.put("chinmay", 26);
		map.put("pratik", 30);
		map.put("ghate", 24);
		map.put(null, 88);
		map.put("tetu", null);
		map.put("atharv", null);
		
		System.out.println(map.size());
		System.out.println(map);
		
		System.out.println(map.get("Shubham"));
		
		map.put("Shubham", 31);
		System.out.println(map.get("Shubham"));
		
		map.remove("chinmay");
		System.out.println(map);
		
		for(Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " :" + entry.getValue());
		}
		
	}

}
