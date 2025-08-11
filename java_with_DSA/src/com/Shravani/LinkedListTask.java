package com.Shravani;

import java.util.LinkedList;

public class LinkedListTask {

	public static void main(String[] args) {
		LinkedList<String> fruits = new LinkedList<String>();
		fruits.add("Apple");
		fruits.add("Mango");
		System.out.println(fruits);
		fruits.addFirst("banana");
		fruits.addLast("Pineapple");
		
		System.out.println(fruits);
		
	}

}
