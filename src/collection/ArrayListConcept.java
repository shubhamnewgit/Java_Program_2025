package collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayListConcept {

	public static void main(String[] args) {
		
		//Integer array
		ArrayList<Integer> arr = new ArrayList<Integer>();
		
		arr.add(20);
		arr.add(30);
		arr.add(90);
		arr.add(5);
		arr.add(50);
		System.out.println(arr.size());
		System.out.println(arr);
		
		for(Integer ar : arr) {
			System.out.println(ar);
		}
		
		System.out.println("---------**********---------");
		for(int i=0; i<=arr.size()-1; i++) {
			System.out.println(arr.get(i));
		}
		
		Collections.sort(arr);
		System.out.println(arr);
		
		//by usinhg Arays.asList
		//immutable arraylist
		List<Integer> list = Arrays.asList(2,3,8,4,5,7);
		System.out.println(list);
		
		//mutable array list
		ArrayList<String> a = new ArrayList<String>(Arrays.asList("shubham", "snehal", "akshay"));
		System.out.println(a.size());
		
		a.add("nikku");
		a.add("chikku");
		System.out.println(a.size());
		
		
		ArrayList<Integer> ar  = new ArrayList<Integer>();
		ar.add(200);
		ar.add(300);
		ar.add(400);
		ar.add(500);
		
		System.out.println(ar.size());
		ar.remove(2);
		System.out.println(ar.size());
		

		//Object array
		
		ArrayList<Object> al = new ArrayList<Object>();
		ArrayList<Object> al2 = new ArrayList<Object>(Arrays.asList("pratik",30,"76.99")); 
		
		al.add("Shubham");
		al.add(22.89);
		al.add(29);
		al.add("amravati");
		al.add("LTI");
		System.out.println(al);
		System.out.println(al2);
		
		//Size
		System.out.println(al.size());
		System.out.println(al2.size());
		
		//addAll
		//al.addAll(al2);
		//System.out.println(al);
		
		al.addAll(0, al2);
		System.out.println(al);
		
		//swap
		Collections.swap(al, 1, 3);
		System.out.println(al);
		
		Collections.swap(al, 3, 4);
		System.out.println(al);
		
		//Contains
		System.out.println(al.contains("Shubham"));
		
		//containsAll
		System.out.println(al.containsAll(al2));
		
		
		//removeAll
		al.removeAll(al2);
		System.out.println(al);
		
		//remove
		al.remove(4);
		System.out.println(al);
		
		al.add("LTI");
		
		
		//isEmpty
		System.out.println(al.isEmpty());
		
		//indexOf
		System.out.println(al.indexOf("amravati"));
		
		//set
		al.set(3, "Gopal Nagar");
		System.out.println(al);
		
		//convert to Array
		Object ary[] = al.toArray();
		System.out.println(ary.length);
		
		System.out.println(ary[0]);
		System.out.println(Arrays.toString(ary));
		
		//convert array to arraylist
		ArrayList<Object> newal = new ArrayList<Object>(Arrays.asList(ary));
		System.out.println(newal);
		newal.add("magpur");
		System.out.println(newal.size());
		System.out.println(newal);
		
		//clear
		al.clear();
		System.out.println(al);
		System.out.println(al.size());
		
		
		
		
		
		
		
		

	}

}
