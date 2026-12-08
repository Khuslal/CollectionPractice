package com.collections.linkedList;

import java.util.LinkedList;

public class LinkedListClass {
	LinkedList<String> music = new LinkedList<>();

	// add elements in linked list
	public void addElements() {
		music.add("Lag Jaa Gale");
	}

	// addFirst()
	public void addFirst() {
		music.addFirst("Sawan Aaya");
	}

	// addLast()
	public void addLast() {
		music.addLast("Mera Jindagi Ke Malik");
	}

	// removeFirst()
	public void removeFirst() {
		music.removeFirst();
	}

	// removeLast()
	public void removeLast() {
		music.removeLast();
	}

	// retrieves the first element without removing it
	public void peek() {
		music.peek();
	}

	// retrieves and removes the first element
	public void poll() {
		music.poll();
	}

	// Printing LinkedList Elements
	public void printElements() {
		for (String m : music) {
			System.out.println(m);
		}
	}
}
