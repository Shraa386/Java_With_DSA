package com.Shravani;

import java.util.HashMap;

public class SimpleHashMap {

	public static void main(String[] args) {
		HashMap<Integer,String> studentList = new HashMap<Integer, String>();
		
		studentList.put(1,"Eminem");
		studentList.put(2,"Ice Cube");
		studentList.put(3, "snoop");
		studentList.put(4, "snoop");
		
		System.out.println(studentList);
	}

}
