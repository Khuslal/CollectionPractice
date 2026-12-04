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

	public void findFirstAndLastIndex(String item) {

		if (list.indexOf(item) == -1) {
			System.out.println(item + " is not in the list.");
		} else {
			System.out.println("First index of " + item + ": " + list.indexOf(item));
			System.out.println("Last index of " + item + ": " + list.lastIndexOf(item));
		}
	}

}
