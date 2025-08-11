package com.Shravani;

public class Task7 {

	public static void main(String[] args) {
		int[] arr = {1,4,2,6,8,3,9,5};
		int count = 0;
		
		for(int i = 0;i < arr.length;i++) {
			if(arr[i] % 2 != 0) {
				count++;
			}
			
		}
		System.out.println(count);

	}

}
