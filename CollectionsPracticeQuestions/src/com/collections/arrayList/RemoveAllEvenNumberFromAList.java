package com.collections.arrayList;

import java.util.ArrayList;
import java.util.List;

public class RemoveAllEvenNumberFromAList {
	public static void removeAllEvenNumber() {
		List<Integer> list = new ArrayList<>();
		list.add(45);
		list.add(2505);
		list.add(98);
		list.add(450);
		list.add(765);
		list.add(1563);
		System.out.println(list);
		
		list.removeIf(x -> x%2 == 0);
		
		list.forEach(x -> {
			System.out.println(x);
		});
	}
}
