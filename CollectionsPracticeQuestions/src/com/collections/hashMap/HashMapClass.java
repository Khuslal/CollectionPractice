package com.collections.hashMap;

import java.util.HashMap;
import java.util.Map;

public class HashMapClass {
	Map<Integer, String> map = new HashMap<>(); // Unique-Key
	Map<String, String> maps = new HashMap<>(); // Unique-Key

	public void addHashMap() {

		// HashMap = Unique Key
		maps.put("Nepal", "Default-Choice");
		maps.put("Denmark", "Better-Life");
		maps.put("Brazil", "Good-Life");
		maps.put("China", "Struggling-Life");
		maps.put("Brazil", "Best-Life");
		maps.put("Switzerland", "Best-Life");

		map.put(24, "Afganistan");
		map.put(5, "Bhutan");
		map.put(5, "Denmark");
		map.put(110, "China");
		map.put(39, "America");
	}

	public void printHashMap() {
		System.out.println();
		// values() = values
		for (String ref : map.values()) {
			System.out.print("Value Testing : " + ref+" | ");
		}

		System.out.println();
		// keySet() = key + value
		for (Integer intRef : map.keySet()) {
			System.out.println("Key : " + intRef + " | Value : "+ map.get(intRef));
		}

		System.out.println();
		// keySet() = key + value
		for (String stringRef : maps.keySet()) {
			System.out.println("Key : " + stringRef + " || Value : " + maps.get(stringRef));
		}
	}
}
