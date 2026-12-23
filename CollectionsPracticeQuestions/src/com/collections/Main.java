package com.collections;

import com.collections.arrayList.ArrayListCode;
import com.collections.arrayList.ArrayToListToArray;
import com.collections.arrayList.RemoveAllEvenNumberFromAList;
import com.collections.arrayList.RemoveDuplicateFromArrayListInteger;
import com.collections.arrayList.ReverseArrayListManually;
import com.collections.groupalistofstring.GroupAListOfString;
import com.collections.hashMap.CountFrequencyOfEachWord;
import com.collections.hashMap.EmployeeSalary;
import com.collections.hashMap.FirstNonRepeatingChar;
import com.collections.hashMap.HashMapClass;
import com.collections.linkedList.LargestSmallestAndSecondLargestElement;
import com.collections.linkedList.LinkedListClass;
import com.collections.linkedList.MergeLists;
import com.collections.linkedhashmap.SortByKeyAndThenByValue;

public class Main {
	public static void main(String[] args) {
		ArrayListCode alc = new ArrayListCode();
//		alc.addItem("Sita");
//		alc.addItem("Ram");
//		alc.addItem("Laxman");
//		alc.addItem("Bharat");
//
//		alc.printList();
//		alc.removeList("Laxman");
//		alc.printList();
//		alc.removeListByValue(2);
//		alc.addItem("Sita");
//		alc.printList();
//		alc.printListSize();
//		alc.printGivenItem("Sita");
//		alc.printList();
//		alc.findFirstAndLastOccurrence("Sita");
//		alc.forLoop();
//		alc.enhancedforLoop();
//		alc.forEach();
//		
		ArrayToListToArray atltl = new ArrayToListToArray();
//		atltl.addInsideList("EMBLICA");
//		atltl.arrayToListToArray();
//		
		HashMapClass hmc = new HashMapClass();
//		hmc.addHashMap();
//		hmc.updateHashMap();
//		hmc.removeHashMap();
//		hmc.printHashMap();
//		hmc.putIfAbsent();
//		hmc.getOrDefault();
//		hmc.keySet();
//		hmc.values();
//		hmc.entrySet();
//		
		LinkedListClass llc = new LinkedListClass();
//		llc.addElements();
//		llc.addFirst();
//		llc.addLast();
//		llc.removeFirst();
//		llc.removeLast();
//		llc.peek();
//		llc.poll();
//		llc.printElements();
//		
		RemoveDuplicateFromArrayListInteger rdfal = new RemoveDuplicateFromArrayListInteger();
//		rdfal.addArrayList();
//		rdfal.autoRemoveArrayList();
		
		LargestSmallestAndSecondLargestElement lsasl = new LargestSmallestAndSecondLargestElement();
//		lsasl.addToList();
//		lsasl.findLargestElement();
//		lsasl.findSmallestElement();
//		lsasl.findSecondLargestElement();
		
		ReverseArrayListManually ralm = new ReverseArrayListManually();
//		ralm.addList();
//		ralm.reverseArray();
//		ralm.reverseArrayList();
		
		CountFrequencyOfEachWord cfoew = new CountFrequencyOfEachWord();
//		cfoew.countFrequency();
		
		FirstNonRepeatingChar fnrc = new FirstNonRepeatingChar();
//		fnrc.findFirstNonRepeatingChar();
		
//		MergeLists ml = new MergeLists();
//		ml.addList();
		// making static method helps to run as below if there is single method to call
		// without creating an object
//		MergeLists.addList();
		
//		RemoveAllEvenNumberFromAList.removeAllEvenNumber();
		
		EmployeeSalary es = new EmployeeSalary();
//		es.addEmployeeSalary();
		
		SortByKeyAndThenByValue skv = new SortByKeyAndThenByValue();
//		skv.sortByKeyAndValue();
		
		GroupAListOfString gls = new GroupAListOfString();
		gls.groupAListOfString();
	}
}
