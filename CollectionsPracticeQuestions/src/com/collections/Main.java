package com.collections;

import com.collections.arrayList.ArrayListCode;

public class Main {
	public static void main(String[] args) {
		ArrayListCode alc = new ArrayListCode();
		alc.addItem("Sita");
		alc.addItem("Ram");
		alc.addItem("Laxman");
		alc.addItem("Bharat");

		alc.printList();
		alc.removeList("Laxman");
		alc.printList();
		alc.removeListByValue(2);
		alc.addItem("Sita");
		alc.printList();
		alc.printListSize();
		alc.printGivenItem("Sita");
		alc.printList();
		alc.findFirstAndLastOccurrence("Sita");
		alc.forLoop();
		alc.enhancedforLoop();
		alc.forEach();
	}
}
