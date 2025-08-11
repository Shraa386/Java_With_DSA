package com.Shravani;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListTask {

	public static void main(String[] args) {
		ArrayList<String> students = new ArrayList<String>();
		
		students.add("Shravani");
		students.add("Grace Rachel");
		students.add("Aarya");
		students.add("Sneha");
		students.add("Yuvraj");
		
		Collections.sort(students);
		
		System.out.println(students);

	}

}
