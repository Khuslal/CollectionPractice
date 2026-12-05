package com.collections.arrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayToListToArray {
	String arr[] = { "apple", "banana", "carrot", "dragon-fruit" };

	// Type change from : Array-To-List
	List<String> list = new ArrayList<>(Arrays.asList(arr));

	// Adding element inside list
	public void addInsideList(String str) {
		list.add(str);
	}

	// Printing the value inside of array and list
	public void arrayToListToArray() {

		for (String ar : arr) {
			System.out.println("Array : " + ar);
		}

		for (String ls : list) {
			System.out.println("Array-To-List : " + ls);
		}

		// Type change from : List-To-Array
		
		// Placing inside a method is compulsory here 
		// to prevent the (array i.e. Instance-Variable) from creating immediately after the
		// object creation which leads to not getting the list.add("EMBLICA"); as it was on 
		// 3rd steps of object creation i.e. 1st : arr, 2nd : list, 3rd : array
		// and atltl.addInsideList("EMBLICA") is on the 4th step as it is a method.
		String array[] = list.toArray(new String[0]);
		
		for (String a : array) {
			System.out.println("List-To-Array : " + a);
		}

	}

}
