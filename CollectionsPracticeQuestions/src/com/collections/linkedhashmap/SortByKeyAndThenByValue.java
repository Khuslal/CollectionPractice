package com.collections.linkedhashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class SortByKeyAndThenByValue {

	public void sortByKeyAndValue() {
		Map<String, Integer> unsorted = new HashMap<>();
		unsorted.put("Santosh", 31);
		unsorted.put("Rakesh", 36);
		unsorted.put("Dhiraj", 28);
		unsorted.put("Suresh", 54);
		unsorted.put("Subhab", 96);

		System.out.println(unsorted);
		Map<String, Integer> sortedByKey = new TreeMap<>(unsorted);
		System.out.println("Sorted By Key(Alphabet) : " + sortedByKey);

		Map<String, Integer> sortedByValue = unsorted.entrySet()
				.stream()
				.sorted(Map.Entry.comparingByValue())
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new
				));
		System.out.println("Sorted By Value(Integer) : " + sortedByValue);
	}
}
