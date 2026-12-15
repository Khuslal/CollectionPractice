package com.collections.hashMap;

import java.util.HashMap;
import java.util.Map;

public class CountFrequencyOfEachWord {
	String sentence = "Java has the Spring Boot framework, which automates the manual tasks.";

	// ^ = match anything that aren't listed here with "" empty.
	String refined = sentence.toLowerCase().replaceAll("[^a-z0-9\\s]", "");

	public void countFrequency() {
		System.out.println(refined + "\n");

		// Count frequencies using a HashMap
		Map<String, Integer> frequencyMap = new HashMap<>();

		// \\s+ Split the sentence by one or more spaces
		String[] words = refined.split("\\s+");
		for (String word : words) {
			if (!word.isEmpty()) {
				frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
			}
		}

		// Print the repeated word frequency as results
		for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
	}
}
