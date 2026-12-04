package com.collections;

import com.collections.arrayList.ArrayListCode;

public class Main {
	public static void main(String[] args) {
		ArrayListCode alc = new ArrayListCode();
		alc.addItem("Sita");
		alc.addItem("Nepal");
		alc.addItem("Ram");
		
		alc.printList();
		
		alc.removeList("Nepal");
		
		alc.printList();
	}
}
