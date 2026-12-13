package com.collections.arrayList;

import java.util.ArrayList;
import java.util.List;

public class ReverseArrayListManually {
	List<Integer> list = new ArrayList<>();
	
	public void addList() {
		list.add(45);
		list.add(51);
		list.add(34);
		list.add(34);
		list.add(56);
		list.add(48);
		System.out.println(list);
	}
	
	// reverse array list without Collections.reverse()
	public void reverseArray() {
		int first = 0;
		int last = list.size() - 1;

		while(first < last) {
			int temp = list.get(first);
			list.set(first, list.get(last));
			list.set(last, temp);
			first++;
			last--;
		}
		System.out.println(list);
	}
	
	// reverse array list
	public void reverseArrayList() {
		System.out.println(list.reversed());
	}
}
