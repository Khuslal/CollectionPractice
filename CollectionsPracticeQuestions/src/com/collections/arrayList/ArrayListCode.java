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
		System.out.println("List items : "+ list);
	}
	
	public void removeList(String item) {
		list.remove(item);
	}
	
	public void removeListByValue(int val) {
		list.remove(val);
	}
	
	public void printListSize() {
		System.out.println("ArrayList Size: "+list.size());
	}
	
	public void printGivenItem(String item) {
		System.out.println(list.contains(item));
	}
}
