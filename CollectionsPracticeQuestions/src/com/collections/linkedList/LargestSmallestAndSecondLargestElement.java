package com.collections.linkedList;

import java.util.LinkedList;
import java.util.List;

public class LargestSmallestAndSecondLargestElement {
	// find the largest, smallest and 2nd largest element in a list without using
	// sort
	List<Integer> list = new LinkedList<>();

	public void addToList() {
		list.add(45);
		list.add(65);
		list.add(20);
		list.add(21);
		list.add(65);
		list.add(45);
		list.add(19);
		System.out.println(list);
	}

	// find largest
	public void findLargestElement() {

		int l = 0;
		int count = 0;
		for (Integer i : list) {
			if (i > l) {
				l = i;
				count = 1;
			} else if (i == l) {
				count++;
			}
		}

		if (count > 1) {
			System.out.println("The largest value which repeats " + "are : " + l + " with count : " + count);
		} else {
			System.out.println("The largest value is : " + l);
		}
	}
	
	// find smallest
	public void findSmallestElement() {

		int s = Integer.MAX_VALUE;
		int count = 0;
		for (Integer i : list) {
			if (i < s) {
				s = i;
				count = 1;
			} else if (i == s) {
				count++;
			}
		}

		if (count > 1) {
			System.out.println("The smallest value which repeats " + "are : " + s + " with count : " + count);
		} else {
			System.out.println("The smallest value is : " + s);
		}
	}
	
	// find second-largest
	public void findSecondLargestElement() {

		int l = Integer.MIN_VALUE;
		int sl = Integer.MIN_VALUE;
		int count = 0;
		for (Integer num : list) {
			if (num > l) {
				sl = l;
				count = 1;
				l = num;
			} else if (num == sl) {
				count++;
			}
		}

		if (count > 1) {
			System.out.println("The 2nd largest value which repeats " + "are : " + sl + " with count : " + count);
		} else {
			System.out.println("The 2nd largest value is : " + sl);
		}
	}
}
