package com.collections.hashMap;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapClass {
	Map<Integer, String> map = new HashMap<>(); // Unique-Key
	Map<String, String> maps = new HashMap<>(); // Unique-Key

	// Adding Key, Value
	public void addHashMap() {

		// HashMap = Unique Key

		// <String, String>
		maps.put("Nepal", "Default-Choice");
		maps.put("Denmark", "Better-Life");
		maps.put("Brazil", "Good-Life");
		maps.put("China", "Struggling-Life");
		maps.put("Brazil", "Best-Life");
		maps.put("Switzerland", "Best-Life");

		// <Integer, String>
		map.put(1180, "Rojan Bajracharya");
		map.put(1489, "Santosh Parajuli");
		map.put(1560, "Dhananjay Rathod");
		map.put(1510, "Chandra Kant Pangeni");
		map.put(1502, "Ashok Pratap Singh");
	}

	// Updating Key, Value
	public void updateHashMap() {
		map.replace(1180, "Roshika Bajracharya");
	}

	// Removing Key, Value
	public void removeHashMap() {
		// remove if key exists
		map.remove(1489);

		// remove only if both "key" and "value" exists
		map.remove(1560, "Dhananjay Chaudhary");
	}

	// putIfAbsent()
	public void putIfAbsent() {
		String existingKey = map.putIfAbsent(1183, "Roshika Bajracharya");
		if (existingKey == null) {
			System.out.println();
			System.out.println("The key in the HashMap does not exists and hence new value added.");
			printHashMap();
		} else {
			System.out.println("The key for the value " + existingKey + " exists.");
		}
	}

	// getOrDefault()
	public void getOrDefault() {
		String val1 = map.getOrDefault(1502, "Riya Tamrakar");
		String val2 = map.getOrDefault(1504, "Riya Tamrakar");
		System.out.println("The key 1502 exists, so : '" + val1 + "' is the return value of that key");
		System.out.println("The key 1504 doesn't exists, so the default value for this key is set as : '" + val2 + "'");
	}

	// Print HashMap's Key Value
	public void printHashMap() {
		System.out.println();
		// values() = values
		for (String ref : map.values()) {
			System.out.print("Value Testing : " + ref + " | ");
		}

		System.out.println();
		// keySet() = key + value
		for (String stringRef : maps.keySet()) {
			System.out.println("Key : " + stringRef + " || Value : " + maps.get(stringRef));
		}

		System.out.println();
		// keySet() = key + value
		for (Integer rollno : map.keySet()) {
			System.out.println("Rollno. : " + rollno + " | Name : " + map.get(rollno));
		}
	}

	// Iterating a Map using keySet()
	public void keySet() {
		Set<Integer> keys = map.keySet();
		for(Integer key : keys) {
			System.out.println("Key: "+key);
		}
	}

	// Iterating a Map using values()
	public void values() {
		Collection<String> values = map.values();
		for(String value : values) {
			System.out.println("Value: "+value);
		}
	}

	// Iterating a Map using entrySet()
	public void entrySet() {
		Set<Entry<Integer, String>> entrySet = map.entrySet();
		for(Entry<Integer, String> set : entrySet) {
			System.out.println("EntrySet : "+set);
		}
	}
}
