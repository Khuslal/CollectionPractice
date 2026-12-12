package com.collections.arrayList;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;

public class RemoveDuplicateFromArrayListInteger {
	List<Integer> list = new ArrayList<>();

	// addArrayList<Integer>
	public void addArrayList() {
		list.add(45);
		list.add(65);
		list.add(34);
		list.add(65);
		list.add(24);
		for (Integer x : list) {
			System.out.println(x);
		}
		System.out.println();
	}

	// autoRemoveArrayList<Integer>
	public void autoRemoveArrayList() {
		LinkedHashSet<Integer> hs = new LinkedHashSet<>(list);
		for (Integer lhs : hs) {
			System.out.println(lhs);
		}
	}
}
