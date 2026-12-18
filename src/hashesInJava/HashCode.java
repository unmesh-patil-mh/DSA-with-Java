package hashesInJava;

import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeMap;

public class HashCode {

	/*
	 * Hash Code : Unique code which is used to assign unique numerical value to our Primitive DataTypes
	 * Hash Function : Converts Primitive type into unique numerical value
	 * Hashing : Used to Convert the large hash value into Range
	 * */
	
	public static void main(String[] args) {
		String name = "Unmesh";
		Integer a = 4356; // Hash value of integer is same as it is unique no
		int h1 = name.hashCode();
		int h2 = a.hashCode();
		System.out.println("Hash Value of " + name + " is: " + h1);
		System.out.println("Hash Value of " + a + " is: " + h2);
		
		
		System.out.println();
		System.out.println("********Hash Map********");
		HashMap<String,Integer> map = new HashMap<>();
//		Stored in form of key -> value pair map.put("Key",Value);
		map.put("Unmesh", 89);
		map.put("Rohan", 92);
		map.put("Yash", 67);
		map.put("Piyush", 84);
		map.put("Aayush", 78);
		map.put("Krishna", 44);
		System.out.println(map);
		System.out.println(map.get("Unmesh")); // To Get the value of the particular key
		System.out.println(map.getOrDefault("Tatya", -1));
		// getOrDefault -> if key present return its value or Give default value as -1
		
		System.out.println();
		System.out.println("*********Hash Set*********");
//		Hash Set is used to store the non - repeated value value which is repeated is stored only once
		HashSet<Integer> set = new HashSet<>();
		set.add(89);
		set.add(33);
		set.add(89);
		set.add(41);
		set.add(41);
		System.out.println(set);
		
		System.out.println();
		System.out.println("*********Tree Map*********");
//		Tree Map - Stores the item in sorted order
		TreeMap<Integer,String> tree = new TreeMap<>();
		tree.put(3,"C");
		tree.put(1,"A");
		tree.put(2,"B");
		System.out.println(tree);
		
	}
	
	/*
	 * Hash Map : Non-Synchronized so it is not thread safe
	 * Hash Table : Synchronized is it is thread safe
	 * */
}
