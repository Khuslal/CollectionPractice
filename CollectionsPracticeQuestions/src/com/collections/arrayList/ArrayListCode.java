package com.collections.arrayList;

import java.util.ArrayList;

public class ArrayListCode {
	private ArrayList<String> list;

	public ArrayListCode() {
		this.list = new ArrayList<>();
	}

	public void addItem(String item) {
		list.add(item);
	}

	public void printList() {
		System.out.println("List items : " + list);
	}

	public void removeList(String item) {
		list.remove(item);
	}

	public void removeListByValue(int val) {
		list.remove(val);
	}

	public void printListSize() {
		System.out.println("ArrayList Size: " + list.size());
	}

	public void printGivenItem(String item) {
		if (list.contains(item)) {
			System.out.println("Item Length: " + item.length());
			System.out.println("First and Last of: " + item);
			System.out.println(item.charAt(0) + " and " + item.charAt(item.length() - 1));
		}
	}

	public void findFirstAndLastOccurrence(String item) {

		if (list.indexOf(item) == -1) {
			System.out.println(item + " is not in the list.");
		} else {
			// First occurrence : same item at [n]th index at 1st position in ArrayList
			// Last occurrence : same item at [n]th index at last position in ArrayList
			// ["Nepal", "Japan", "Us", "Japan", "Japan"]
			// here, Index of Japan at: 1st occurrence = [1], and last occurrence = [4]

			System.out.print("First occurrence of " + item + ": " + list.indexOf(item));
			System.out.println(", Last occurrence of " + item + ": " + list.lastIndexOf(item));
		}
	}

	// iterate a list using for loop
	public void forLoop() {
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
	}

	// iterate a list using enhanced for loop
	public void enhancedforLoop() {
		for (String lists : list) {
			System.out.println(lists);
		}
	}
	
	// iterate a list using for each with lambda
	public void forEach() {
		list.forEach(lists -> System.out.println(lists));
	}

}
