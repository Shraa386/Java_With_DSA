package com.Shravani;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Scanner;

public class Task1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashSet<String> fruitset = new HashSet<String>();
		LinkedList<String> fruitList = new LinkedList<String>();
		
		System.out.println("Enter 5 fruits name: ");
		for(int i = 0;i<5;i++) {
			String fruit = sc.nextLine();
			if(!fruitset.contains(fruit)) {
				fruitset.contains(fruit);
				fruitList.add(fruit);
				
			}
		}
		System.out.println("fruits in basket"+ fruitList);
		System.out.println("fruit count"+fruitList.size());
		
		

	}

}
