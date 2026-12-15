package com.collections.hashMap;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingChar {
	public void findFirstNonRepeatingChar() {
		String value = "Character";
		String word = value.toLowerCase();
		String[] singleChar = word.split("");

		Map<String, Integer> frequency = new HashMap<>();
		for (String character : singleChar) {
			frequency.put(character, frequency.getOrDefault(character, 0) + 1);
		}

		// Passing array variable i.e. singleChar to match the accurate index for 1st
		// non-repeating char
		for (String character : singleChar) {
			if (frequency.get(character) == 1) {
				System.out.println("First non-repeating character : " + character);
				break;
			}
		}
	}
}
