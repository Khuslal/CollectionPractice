package com.collections.linkedList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class MergeLists {
	public static void addList() {
		List<Integer> list1 = new ArrayList<>();
		list1.add(34);
		list1.add(54);
		
		List<Integer> list2 = new LinkedList<>();
		list2.add(45);
		list2.add(67);
		
		List<Integer> mergedList = new ArrayList<>();
		mergedList.addAll(list1);
		mergedList.addAll(list2);
		
		Collections.sort(mergedList);
		System.out.println(mergedList);
		
	}
}
