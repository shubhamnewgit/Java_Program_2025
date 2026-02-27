package collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapConceptBySDET {

	public static void main(String[] args) {
		
		Map<String,String> map = new HashMap<String,String>();
		map.put("Shubham", "Quality Engg");
		map.put("pratik", "Devops");
		map.put("chinmay", "dev");
		map.put("ghate", "UI dev");
		map.put("vipin", "manager");
		map.put("snehal", "cloud engg");
		
		
		System.out.println(map.containsKey("Shubham")); //true
		System.out.println(map.containsValue("cloud engg")); //true
		System.out.println(map.get("chinmay"));  //dev
		System.out.println(map.isEmpty()); // false
		System.out.println(map.keySet()); // [vipin, snehal, pratik, chinmay, ghate, Shubham]
		System.out.println(map.values()); // [manager, cloud engg, Devops, dev, UI dev, Quality Engg]
		System.out.println(map.entrySet()); // [vipin=manager, snehal=cloud engg, pratik=Devops, chinmay=dev, ghate=UI dev, Shubham=Quality Engg]
		
		//get all keys
		for(String keys : map.keySet()) {
			System.out.println(keys);
		}
		
		System.out.println("-------*********------------");
		
		//get all values 
		for(String val : map.values()) {
			System.out.println(val);
		}
		
		System.out.println("-----********------");
		
		//get all entry one by one
		for(Map.Entry<String, String> entry : map.entrySet()) {
			System.out.println(entry);	
		}
		
		System.out.println("------*****-------");
		
		//get the valus based on keys
		for(String keys : map.keySet()) {
			System.out.println(keys + ":" + map.get(keys));
		}
		
		
		System.out.println("get entry based on entry ineterface methos");
		//get entry based on entry ineterface methos
		for(Map.Entry<String, String> entry : map.entrySet()) {
			String key = entry.getKey();
			String value = entry.getValue();
			System.out.println(key + ":"+ value);
		}
		
		
		System.out.println("----Iterator-----");
		//get entry by using iterator
		Set ent = map.entrySet();
		Iterator itr = ent.iterator();
		while(itr.hasNext()) {
			Object entry = itr.next();
			//Or
			//Map.Entry entry = (Entry) itr.next();
			System.out.println(entry);
		}
		
		

	}

}
