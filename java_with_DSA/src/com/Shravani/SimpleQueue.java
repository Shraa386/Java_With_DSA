package com.Shravani;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;

public class SimpleQueue {

	public static void main(String[] args) {
		Queue<String> Names = new LinkedList<String>();
		Names.add("shravani");
		Names.add("grace rachel");
		Names.add("sneha");
		Names.add("arya");
		Names.add("yuvraj");
	
		System.out.println(Names);
		System.out.println(Names.peek());
	}

}
