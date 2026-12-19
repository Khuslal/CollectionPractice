package com.collections.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RemoveAllEvenNumberFromAList {
	public static void removeAllEvenNumber() {
		List<Integer> list = new ArrayList<>();
		list.add(45);
		list.add(505);
		list.add(98);
		list.add(450);
		list.add(765);
		list.add(1563);
		System.out.println(list);

		// 1. removing even number from list using for loop;
//		for (int i = list.size() - 1; i >= 0; i--) {
//
//			if (list.get(i) % 2 == 0) {
//				list.remove(i);
//			}
//		}

		// After Removing Even Numbers
//		list.forEach(x -> {
//			System.out.println(x);
//		});

		// 2. removing even number from list using iterator.remove();
//		Iterator<Integer> iterator = list.iterator();
//		while (iterator.hasNext()) {
//			if (iterator.next() % 2 == 0) {
//				iterator.remove();
//			}
//		}
//		list.forEach(x -> {
//			System.out.println(x);
//		});

		// 3. removing even number from list using list.removeIf();
		list.removeIf(x -> x % 2 == 0);

		list.forEach(x -> {
			System.out.println(x);
		});

	}
}
