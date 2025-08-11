package com.Shravani;

import java.util.HashMap;
import java.util.Stack;

public class Task2 {

	public static void main(String[] args) {
		HashMap<Integer,String> studentlist = new HashMap<Integer, String>();
		Stack<String> names = new Stack<String>();
		
		studentlist.put(1, "Shravani");
		studentlist.put(2, "Grace");
		studentlist.put(3, "Sneha");
		
		System.out.println(studentlist);
		
		names.push("Shravani");
		names.push("Grace");
		names.push("Sneha");
		
		System.out.println(names.peek());
	}

}
