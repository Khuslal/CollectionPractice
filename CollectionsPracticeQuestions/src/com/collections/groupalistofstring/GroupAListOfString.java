package com.collections.groupalistofstring;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAListOfString {
	public void groupAListOfString() {
		/*
		 * // using List.of() carries only unique key Map<Integer, List<String>> map =
		 * new HashMap<>(); map.put(2045, List.of("santosh07")); map.put(126,
		 * List.of("rajesh01")); map.put(243, List.of("bishesh173"));
		 * System.out.println(map);
		 * 
		 * // adding key and creating arraylist as value inside hashmap map.put(25, new
		 * ArrayList<>()); // adding multiple value for existing unique key is possible
		 * due to ArrayList() map.get(25).add("dhanush"); map.get(25).add("shristi");
		 * System.out.println(map);
		 */
		List<String> names = List.of("Ram", "Hari", "Sita", "Bob", "Komal", "Jyoti");
		Map<Integer, List<String>> map = new HashMap<>();
		for (String name : names) {
			map.put(name.length(), new ArrayList<>());
			map.get(name.length()).add(name);
		}
		for (Map.Entry<Integer, List<String>> m : map.entrySet()) {
			System.out.println("Group of " + m.getKey() + " : " + m.getValue());
		}
	}
}
